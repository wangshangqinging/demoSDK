package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.ShopCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory,Integer> {
    /**
     * 服务端：
     * 模糊查询
     */
    List<ProductCategory> findByNameContaining(String name);
    /**
     * 校验指定店铺下，产品分类的name+type是否已存在
     * @param shopId 店铺ID
     * @param name 分类名称
     * @param type 分类类型
     * @return true-存在，false-不存在
     */
    boolean existsByShopIdAndNameAndType(Integer shopId, String name, String type);
    /**
     * 1.根据店铺id获取商品分类
     *
     * */
    List<ProductCategory> findByShopId(Integer shopId);
    /**
     * 2.根据店铺id获取商品分类
     *
     * */
    List<ProductCategory> findByShopIdAndStatus(Integer shopId,Integer Status);
    /**
     * 根据店铺ID统计产品分类数量
     */
    long countByShopId(Integer shopId);


}
