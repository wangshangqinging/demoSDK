package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.bo.ProductBo;
import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.repository.ProductCategoryRepository;
import com.hanma.jingdong0313.repository.ProductRepository;
import com.hanma.jingdong0313.service.ProductBoService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductBoServiceImpl implements ProductBoService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductCategoryRepository productCategoryRepository;



    @Override
    public List<ProductBo> getProduct(Integer shopId){
        //1.用来接收组装好的数据返回给控制层
        List<ProductBo> list=new ArrayList<>();
        //2.通过店铺ip查找店铺的所有商品
        List<Product> products = productRepository.findByShopId(shopId);
        //3.通过店铺ip查找店铺的所有商品分类
        List<ProductCategory> productCategoryList = productCategoryRepository.findByShopId(shopId);

        //4.将商品分类和商品组装到 组装类BO中，存放到集合，将集合返回给前端
        //遍历所有的商品分类集合
        for(ProductCategory productCategory:productCategoryList){
            //创建一个组装类
            ProductBo productBo=new ProductBo();
            BeanUtils.copyProperties(productCategory,productBo);//两个参数：将一个对象里面的变量复制到另一个对象 例子：A和B，将A中的变量复制到B当中，A和B中的字段名称要相同

            List<Product> proList=new ArrayList<>();//ProductBo里面的product需要一个集合接收，再放进去；
            //遍历所有的商品集合
            for(Product product:products){
                if(productCategory.getType().equals(product.getType())){ //这一步才是商品分类放到一个商品类型的关键；
                    proList.add(product);
                }
            }
            productBo.setProducts(proList);
            list.add(productBo);

        }

        return list;
    }
}
