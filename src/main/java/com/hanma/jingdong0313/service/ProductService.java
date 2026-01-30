package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.bo.ProductCategoryBo;
import com.hanma.jingdong0313.pojo.bo.ShopBo;
import com.hanma.jingdong0313.pojo.dto.CartDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ProductService {

    Product save(Product product);
    Product findOne(Integer id);
    Page<Product> findAll(Pageable pageable);
    List<ProductCategoryBo> findByShopId(Integer shopId);

    /**
     * 服务端：
     * 根据id查找产品
     */
    public Product findById(Integer id);
    /**
     * 服务端：
     * 删除产品（）
     * */
    public void deleteProduct(Integer id);

    /**
     * 服务端：
     * 查找所有产品(分页)
     * */
    Page<Product> findAllList(Integer page, Integer size);

    /**
     * 用户端：
     * 减库存
     */
    void decreaseStock(List<CartDTO> cartDTOList);
    /**
     * 用户端：
     * 加库存
     */
    void increaseStock(List<CartDTO> cartDTOList);
    /**
     * 用户端首页：
     * 根据关键词搜索并组装ShopBo
     * @param keyword 搜索关键词
     * @return 店铺+商品组合的ShopBo列表
     */
    List<ShopBo> searchShopAndProductByKeyword(String keyword);
}
