package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.ShopCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 店铺持久层
 * */
@Repository
public interface ShopRepository extends JpaRepository<Shop,Integer>, JpaSpecificationExecutor<Shop> {
    Page<Shop> findAllByStateOrderByIdDesc(Pageable pageable, Integer state);

    /**
     * 服务端：
     * 查询是否存在指定类目ID的店铺
     * @param cateId 类目ID
     * @return 存在返回true，否则false
     */
    boolean existsByCateId(Integer cateId);
    /**
     * 服务端：
     * 模糊查询
     */
    List<Shop> findByNameContaining(String name);
}
