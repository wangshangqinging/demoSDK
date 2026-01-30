package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.exception.ProductCategoryException;
import com.hanma.jingdong0313.mapper.ProductCategoryMapper;
import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.dto.CategoryProductDTO;
import com.hanma.jingdong0313.repository.ProductCategoryRepository;
import com.hanma.jingdong0313.repository.ProductRepository;
import com.hanma.jingdong0313.repository.ShopRepository;
import com.hanma.jingdong0313.service.ProductCategoryService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
@Slf4j
public class ProductCategoryServiceImpl implements ProductCategoryService {
    @Autowired
    private ProductCategoryRepository repository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ShopRepository shopRepository;

    /**
     * NOTE:MyBatis 的 Mapper 是「动态代理类」，Spring 按类型注入匹配不到
     * ProductCategoryMapper 是接口，MyBatis 启动后会动态生成它的代理实现类，
     * 但这个代理类的类型不是 ProductCategoryMapper 本身（是类似 com.sun.proxy.$ProxyXXX 的动态类）。
     * @Autowired：按「类型」注入，Spring 找不到「类型为 ProductCategoryMapper 的 Bean」，所以爆红；
     * @Resource：按「名称」注入（默认取变量名productCategoryMapper），MyBatis 注册的 Mapper Bean 名称刚好是这个，能匹配到，所以不爆红。
     *
     *
     */
    @Resource
//    @Autowired
    private ProductCategoryMapper productCategoryMapper;

    @Override
    public List<CategoryProductDTO> listAllCategoryWithProduct() {
        // 调用Mapper的查询所有方法
        return productCategoryMapper.selectAllCategoryWithProduct();
    }

    @Override
    public CategoryProductDTO getCategoryWithProductById(Integer categoryId) {
        // 调用Mapper的按ID查询方法
        return productCategoryMapper.selectCategoryWithProductById(categoryId);
    }

    @Override
    public List<ProductCategory> listTypesByShopId(Integer shopId) {
        return repository.findByShopId(shopId);
    }

    @Override
    public List<ProductCategory> findByLikeName(String name) {
        List<ProductCategory> productCategoryList = repository.findByNameContaining(name);
        return productCategoryList;
    }



    @Override
    public ProductCategory findById(Integer id) {
        ProductCategory productCategory = repository.findById(id).orElse(null);
        return productCategory;
    }

    /**
     * 删除产品分类（包含校验逻辑）
     *
     * @param cateId 产品分类ID
     */
    @Override
    @Transactional
    public void deleteProductCategory(Integer cateId) {
        // 1. 校验分类ID是否为空
        if (cateId == null) {
            log.error("删除产品分类失败：分类ID为空");
            throw new ProductCategoryException("分类ID不能为空");
        }

        // 2. 校验该分类是否存在
        boolean exists = repository.existsById(cateId);
        if (!exists) {
            log.error("删除产品分类失败：分类ID{}不存在", cateId);
            throw new ProductCategoryException("该产品分类不存在");
        }
        // 3. 校验是否有产品关联该分类（产品表type字段=分类表name字段）
        // 先查询分类名称
        ProductCategory productCategory = repository.findById(cateId).get();
        String categoryType = productCategory.getType();
        boolean hasRelatedProduct = productRepository.existsByType(categoryType);
        if (hasRelatedProduct) {
            log.error("删除产品分类失败：分类ID{}下存在关联产品", cateId);
            throw new ProductCategoryException("该分类下存在关联产品，无法删除，请先删除对应产品");
        }

        // 4. 执行删除操作
        repository.deleteById(cateId);
        log.info("产品分类ID{}删除成功", cateId);
    }

    @Override
    public Page<ProductCategory> findAll(Integer page, Integer size) {
        Page<ProductCategory> productCategoryPage= repository.findAll(PageRequest.of(page-1,size));

        return productCategoryPage;
    }

    @Override
    public ProductCategory save(ProductCategory category) {

        Date now = new Date();
        if (category.getId() == null) {
            // ========== 新增逻辑 ==========
            // 1. 获取传入的店铺ID并校验非空
            Integer shopId = category.getShopId();
            if (shopId == null || shopId <= 0) {
                throw new ProductCategoryException("店铺ID不能为空且必须为正整数");
            }

            // 2. 校验店铺ID是否存在（可选，若业务要求必须关联有效店铺）
            boolean shopExists = shopRepository.existsById(shopId);
            if (!shopExists) {
                throw new ProductCategoryException("店铺ID不存在：" + shopId);
            }

            // 3. 校验：该店铺下的name+type是否已存在（若全局唯一则去掉shopId参数）
            boolean exists = repository.existsByShopIdAndNameAndType(
                    shopId,
                    category.getName().trim(),
                    category.getType().trim()
            );
            if (exists) {
                throw new ProductCategoryException("该店铺下已存在名称为【" + category.getName() + "】且类型为【" + category.getType() + "】的产品分类，添加失败");
            }

            category.setShopId(shopId); // 保存店铺ID
            category.setCreateTime(now);
            category.setUpdateTime(now);
        } else {
            // 更新：仅修改更新时间（创建时间不变）
            ProductCategory old = repository.findById(category.getId()).orElseThrow(() -> new RuntimeException("分类不存在"));
            category.setCreateTime(old.getCreateTime()); // 保留原创建时间
            category.setUpdateTime(now); // 更新修改时间
            // 检查type是否发生变化
            if (!old.getType().equals(category.getType())) {
                // 同步更新产品表中对应的type字段
                List<Product> products = productRepository.findByType(old.getType());
                for (Product product : products) {
                    product.setType(category.getType()); // 改为新的type
                    productRepository.save(product); // 保存产品修改
                }
            }
        }
        return repository.save(category);
    }

    @Override
    public ProductCategory findOne(Integer id) {
        return repository.getById(id);
    }

    @Override
    public List<ProductCategory> findByStatus(Integer shopId, Integer status) {
        return repository.findByShopIdAndStatus(shopId, status);
    }
}
