package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.emums.StatusEnum;
import com.hanma.jingdong0313.exception.ProductCategoryException;
import com.hanma.jingdong0313.exception.ProductException;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.exception.ShopException;
import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.pojo.bo.ProductBo;
import com.hanma.jingdong0313.pojo.bo.ProductCategoryBo;
import com.hanma.jingdong0313.pojo.bo.ShopBo;
import com.hanma.jingdong0313.pojo.dto.CartDTO;
import com.hanma.jingdong0313.repository.ProductRepository;
import com.hanma.jingdong0313.repository.ShopRepository;
import com.hanma.jingdong0313.service.ProductCategoryService;
import com.hanma.jingdong0313.service.ProductService;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository repository;

    @Autowired
    private ProductCategoryService categoryService;

    @Autowired
    private ShopRepository shopRepository;


    @Override
    public Product save(Product product) {
        // 1. 校验商品名称、店铺ID、产品分类是否为空（必要参数校验）
        if (!StringUtils.hasText(product.getName())) {
            throw new ProductException("商品名称不能为空");
        }
        if (product.getShopId() == null) {
            throw new ProductException("店铺ID不能为空");
        }
        if (!StringUtils.hasText(product.getType())) { // 假设type为产品分类字段，若为其他字段请调整
            throw new ProductException("产品分类不能为空");
        }

        Date now = new Date();
        if (product.getId() == null) {
            // 1.新增：校验当前店铺+分类下是否已存在同名商品
            boolean exists = repository.existsByShopIdAndTypeAndName(
                    product.getShopId(),
                    product.getType(),
                    product.getName()
            );
            if (exists) {
                throw new ProductException("当前店铺的" + product.getType() + "分类下已存在名称为\"" + product.getName() + "\"的商品");
            }
            // 新增：设置创建时间和修改时间
            product.setCreateTime(now);
            product.setUpdateTime(now);
        } else {
            // 2. 更新商品：仅校验名称修改
            Product oldProduct = repository.findById(product.getId())
                    .orElseThrow(() -> new ProductException("产品不存在"));
            // 仅当名称发生变化时执行校验
            if (!product.getName().equals(oldProduct.getName())) {
                // 校验：原商铺+原分类下，新名称是否已存在（排除自身）
                boolean exists = repository.existsByShopIdAndTypeAndNameAndIdNot(
                        oldProduct.getShopId(),  // 用原商铺ID（当前所属商铺）
                        oldProduct.getType(),    // 用原分类（当前所属分类）
                        product.getName(),       // 新名称
                        product.getId()          // 排除自身
                );
                if (exists) {
                    throw new ProductException("当前店铺的" + oldProduct.getType() + "分类下已存在名称为\"" + product.getName() + "\"的商品");
                }
            }
            // 3. 更新时间（原有逻辑）
            product.setCreateTime(oldProduct.getCreateTime());
            product.setUpdateTime(new Date());
        }
        return repository.save(product);
    }

    @Override
    public Product findOne(Integer id) {
        return repository.getById(id);
    }

    @Override
    public Page<Product> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public List<ProductCategoryBo> findByShopId(Integer shopId) {
        List<ProductCategory> categorys= categoryService.findByStatus(shopId, StatusEnum.STATUS_YES.getCode());
        if(categorys.isEmpty()){
            throw new SellException(ResultEnum.PRODUCTCATEGORY_NOT_EXIST);
        }
        //根据分类获取所有的商品信息
        //这里有两种：循环遍历分类获取商品信息或组装分类id 获取后组装数据(推荐)
                /*Lambda 表达式*/
        //stream() - 为集合创建串行流,可以多次使用这个集合，但是不转换流的话，只能用一次
        //map 对传入的参数进行逻辑处理,过滤filter，遍历forEach；
        //distinct()函数，是去重复函数，在stream 后面进行.distinct()使用
        //Collectors 可以集合成所需要的集合类型
        List<String> categoryTypes = categorys.stream().map(e->e.getType()).collect(Collectors.toList());
        // NOTE 注意错误
        List<Product> products = repository.findByShopIdAndTypeInOrderByIdDesc(shopId,categoryTypes);
        //开始组装数据
        List<ProductCategoryBo> categoryBos = new ArrayList<>();
        for (ProductCategory category:categorys) {
            ProductCategoryBo categoryBo = new ProductCategoryBo();
            List<ProductBo> productBos = new ArrayList<>();
            for (Product product:products) {
                if(category.getType().equals(product.getType()) && product.getStatus().equals(StatusEnum.STATUS_YES.getCode())){
                    ProductBo productBo = new ProductBo();
                    //复制属性到指定目标
                    BeanUtils.copyProperties(product,productBo);
                    productBos.add(productBo);
                }
            }
            BeanUtils.copyProperties(category,categoryBo);
            categoryBo.setProductBoList(productBos);
            categoryBos.add(categoryBo);
        }
        return categoryBos;
    }

    @Override
    public Product findById(Integer id) {
        Product product =repository.findById(id).orElse(null);
        return product;
    }

    @Override
    public void deleteProduct(Integer id) {
        // 1. 校验ID是否为空
        if (id == null) {
            throw new ProductException("产品id不能为空");
        }
        // 2. 校验店铺是否存在
        Product product = repository.findById(id).orElse(null);
        if (product == null) {
            throw new ProductException("产品不存在");
        }
        // 5. 执行删除操作
        repository.delete(product);
    }

    @Override
    public Page<Product> findAllList(Integer page, Integer size) {
        Page<Product> productPage= repository.findAll(PageRequest.of(page-1,size));

        return productPage;
    }

    @Override
    @Transactional
    public void decreaseStock(List<CartDTO> cartDTOList) {
        for (CartDTO cartDTO : cartDTOList) {
            //判断商品是否存在
            Product product = repository.getById(cartDTO.getProductId());
            if(product == null){
                throw new SellException(ResultEnum.PRODUCT_NOT_EXIST);
            }
            //判断库存数量是否足量
            Integer leftStock = product.getProductStock() - cartDTO.getProductQuantity();
            if(leftStock < 0){
                throw new SellException(ResultEnum.PRODUCT_STOCK_ERROR);
            }
            //更新库存
            product.setProductStock(leftStock);
            repository.save(product);
        }
    }

    @Override
    @Transactional
    public void increaseStock(List<CartDTO> cartDTOList) {
        for (CartDTO cartDTO : cartDTOList) {
            //判断商品是否存在
            Product product = repository.getById(cartDTO.getProductId());
            if(product == null){
                throw new SellException(ResultEnum.PRODUCT_NOT_EXIST);
            }
            //判断库存数量是否足量
            Integer leftStock = product.getProductStock() + cartDTO.getProductQuantity();
            if(leftStock < 0 ){
                throw new SellException(ResultEnum.PRODUCT_STOCK_ERROR);
            }
            //更新库存
            product.setProductStock(leftStock);
            repository.save(product);
        }
    }

    @Override
    public List<ShopBo> searchShopAndProductByKeyword(String keyword) {
    // NOTE
    //  1.shopRepository：继承了 JpaRepository<Shop, Integer> 和 JpaSpecificationExecutor<Shop> 的接口实例，由 Spring 动态代理生成实现类；
    //  findAll(Specification<Shop> spec)：JpaSpecificationExecutor 提供的方法，接收一个 Specification 类型的查询条件，返回符合条件的实体列表。
    //  2. (Specification<Shop>) (root, query, criteriaBuilder) -> {...}
    //  这是一个Lambda 表达式，实现了 Specification 接口的 toPredicate 方法（Specification 是函数式接口，仅一个抽象方法）。
    // NOTE
    //   (1)root 代表查询的实体根对象（对应 Shop 实体），可通过它获取实体的字段（如 name）
    //   (2)query	代表查询对象（可用于拼接查询条件、排序、分页等，此处未用到）
    //   (3)criteriaBuilder	条件构造器，用于构建各种查询条件（如 like、eq、gt 等）
        // 1. 先查询**店铺名包含关键词**的所有店铺
        List<Shop> shopsWithKeyword = shopRepository.findAll((Specification<Shop>) (root, query, criteriaBuilder) ->
                criteriaBuilder.like(root.get("name"), "%" + keyword + "%")
        );

        // 2. 查询**商品名包含关键词**的所有商品，并按店铺分组
            List<Product> productsWithKeyword = repository.findAll((Specification<Product>) (root, query, criteriaBuilder) ->
                    criteriaBuilder.like(root.get("name"), "%" + keyword + "%")
           );
    // NOTE   1. productsWithKeyword.stream()
    //        productsWithKeyword：前面查询得到的「名称含关键词的商品列表」（List<Product>）；
    //        .stream()：将普通集合转换为 Java 8 的 Stream 流，开启流式操作（支持过滤、映射、分组等便捷操作）。
    //        2. .collect(Collectors.groupingBy(Product::getShopId))
    //        这是流式操作的 “终止操作”（collect 意为 “收集”），核心是 Collectors.groupingBy() 分组器：
    //        (1) Collectors.groupingBy()
    //        作用：对流中的元素按指定 “分组依据” 进行分组，返回 Map<分组键类型, 分组后的元素列表>；
    //        入参：分组依据（函数式接口，指定用哪个字段作为分组 Key）。
    //        (2) Product::getShopId
    //        这是 Java 8 的方法引用，等价于 Lambda 表达式 product -> product.getShopId()；
    //        含义：以每个 Product 商品对象的 shopId 字段作为分组的 Key（shopId 是 Integer 类型）；
    //        对比 Lambda 写法（更易理解）：
        Map<Integer, List<Product>> productGroupByShopId = productsWithKeyword.stream()
                .collect(Collectors.groupingBy(Product::getShopId));


        // 3. 组装ShopBo（覆盖三种搜索情况）
        List<ShopBo> shopBoList = new ArrayList<>();

        // 情况1+2：店铺名包含关键词找到所有商品 或 商品名包含关键词的店铺找到对应商品和店铺
        for (Shop shop : shopsWithKeyword) {
            ShopBo shopBo = new ShopBo();
            shopBo.setShop(shop);
            // 关联该店铺下匹配关键词的商品
            shopBo.setProductList(productGroupByShopId.getOrDefault(shop.getId(), new ArrayList<>()));
            shopBoList.add(shopBo);
        }

        // 情况3：商品名包含关键词，但店铺名不包含关键词的店铺
        for (Map.Entry<Integer, List<Product>> entry : productGroupByShopId.entrySet()) {
            Integer shopId = entry.getKey();
            // 判断该店铺是否已在前面的列表中（避免重复）
            boolean shopExisted = shopsWithKeyword.stream().anyMatch(shop -> shop.getId().equals(shopId));
            if (!shopExisted) {
                Shop shop = shopRepository.findById(shopId).orElse(null);
                if (shop != null) {
                    ShopBo shopBo = new ShopBo();
                    shopBo.setShop(shop);
                    shopBo.setProductList(entry.getValue());
                    shopBoList.add(shopBo);
                }
            }
        }
        return shopBoList;
    }
}
