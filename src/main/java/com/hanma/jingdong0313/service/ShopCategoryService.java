package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.pojo.dto.CategoryProductDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
/**
 * 商铺分类接口
 *
 * */

public interface ShopCategoryService {
    /**
     * 服务端：
     * 模糊查询
     *
     */
    List<ShopCategory> findByLikeName(String name);
    /**
     * 服务端：
     * 根据id查找店铺分类
     */
    ShopCategory findById(Integer id);
    /**
     * 服务端：
     * 检查指定分类ID下是否存在店铺（含关联校验）
     * @param cateId 类目ID
     * @return 存在返回true，否则返回false
     */
    public void deleteShopCategory(Integer cateId);
    /**
     * 服务端：
     * 分页查找所有商铺
     *
     * */
    public Page<ShopCategory> findAll(Integer page, Integer size);
    /**
     * 服务端修改用：
     * 新增或者修改商铺分类
     *
     * */
    ShopCategory save(ShopCategory shopCategory);
    /**
     * 通过商品id查询一个商铺分类
     *
     * */
    ShopCategory findOne(Integer categoryId);
    /**
     * 查找所有商铺
     *
     * */
    List<ShopCategory> findAll();
    /**
     * 通过状态查找所有商铺
     *
     * */
    List<ShopCategory> findAllByStatus(Integer status);
}
