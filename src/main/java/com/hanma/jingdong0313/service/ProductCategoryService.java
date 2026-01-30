package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.pojo.dto.CategoryProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductCategoryService {
    /**
     * mybatis-plus
     * 查询所有分类+商品
     *
     */
    List<CategoryProductDTO> listAllCategoryWithProduct();
    /**
     * mybatis-plus
     * 按分类ID查分类+商品
     *
     */
    CategoryProductDTO getCategoryWithProductById(Integer categoryId);

    /**
     * 服务端：
     * 根据商铺ID查询产品类型列表
     */
    public List<ProductCategory> listTypesByShopId(Integer shopId);
    /**
     * 服务端：
     * 模糊查询
     */
    List<ProductCategory> findByLikeName(String name);
    /**
     * 服务端：
     * 根据id查找产品分类
     */
    ProductCategory findById(Integer id);
    /**
     * 服务端：
     * 根据ID删除产品分类
     * @param id 分类ID
     */
    public void deleteProductCategory(Integer id);
    /**
     * 服务端：
     * 分页查找所有产品分类
     *
     * */
    public Page<ProductCategory> findAll(Integer page, Integer size);
    ProductCategory save(ProductCategory category);
    ProductCategory findOne(Integer id);
    List<ProductCategory> findByStatus(Integer shopId, Integer status);
}
