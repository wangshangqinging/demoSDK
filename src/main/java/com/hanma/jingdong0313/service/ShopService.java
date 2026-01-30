package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.ShopCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 商品分类业务层
 * */

public interface ShopService {
    /**
     * 服务端：
     * 模糊查询
     *
     */
    List<Shop> findByLikeName(String name);
    /**
     * 服务端：
     * 根据id查找店铺
     */
    Shop findById(Integer id);
    /**
     * 服务端：
     * 删除店铺（做校验是否有产品）
     * */
    public void deleteShop(Integer id);
    /**
     * 服务端：
     * 查找所有地址(分页)
     * */
    Page<Shop> findAllList(Integer page, Integer size);
    /**
     * 保存商铺
     *
     * */
    Shop save(Shop shop);
    /**
     * id查找商铺
     *
     * */
    Shop findOne(Integer id);
    /**
     * 查找所有商铺
     *
     * */
    List<Shop> findAll();
    Page<Shop> findAll(Pageable pageable);
    Page<Shop> findAllByState(Pageable pageable, Integer state);

}
