package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.exception.ShopCategoryException;
import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.repository.ShopCategoryRepository;
import com.hanma.jingdong0313.repository.ShopRepository;
import com.hanma.jingdong0313.service.ShopCategoryService;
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
public class ShopCategoryServiceImpl implements ShopCategoryService {
    // 注入店铺分类数据访问层
    @Autowired
    private ShopCategoryRepository shopCategoryRepository;

    // 注入店铺数据访问层（用于校验关联店铺）
    @Autowired
    private ShopRepository shopRepository;

    @Override
    public List<ShopCategory> findByLikeName(String name) {
        List<ShopCategory> shopCategoryList = shopCategoryRepository.findByNameContaining(name);
        return shopCategoryList;
    }

    @Override
    public ShopCategory findById(Integer id) {
        ShopCategory shopCategory = shopCategoryRepository.findById(id).orElse(null);

        return shopCategory;
    }

    @Override
    public void deleteShopCategory(Integer cateId) {
        // 1. 校验分类ID是否为空
        if (cateId == null) {
            log.error("删除店铺分类失败：分类ID为空");
            throw new ShopCategoryException("分类ID不能为空");
        }

        // 2. 校验该分类是否存在
        boolean exists = shopCategoryRepository.existsById(cateId);
        if (!exists) {
            log.error("删除店铺分类失败：分类ID{}不存在", cateId);
            throw new ShopCategoryException("该店铺分类不存在");
        }

        // 3. 校验是否有店铺关联该分类
        boolean hasRelatedShop = shopRepository.existsByCateId(cateId);
        if (hasRelatedShop) {
            log.error("删除店铺分类失败：分类ID{}下存在关联店铺", cateId);
            throw new ShopCategoryException("该分类下存在关联店铺，无法删除，请先删除对应店铺");
        }

        // 4. 执行删除操作
        shopCategoryRepository.deleteById(cateId);
        log.info("店铺分类ID{}删除成功", cateId);
    }

    @Override
    public Page<ShopCategory> findAll(Integer page, Integer size) {
        Page<ShopCategory> shopCategoryPage= shopCategoryRepository.findAll(PageRequest.of(page-1,size));

        return shopCategoryPage;
    }

    @Override
    @Transactional
    public ShopCategory save(ShopCategory shopCategory) {
        Date now = new Date();
        if (shopCategory.getId() == null) {
            // 新增：设置创建时间和修改时间
            shopCategory.setCreateTime(now);
            shopCategory.setUpdateTime(now);
        } else {
            // 更新：仅修改更新时间（创建时间不变）
            ShopCategory old = shopCategoryRepository.findById(shopCategory.getId()).orElseThrow(() -> new RuntimeException("分类不存在"));
            shopCategory.setCreateTime(old.getCreateTime()); // 保留原创建时间
            shopCategory.setUpdateTime(now); // 更新修改时间
        }
        return shopCategoryRepository.save(shopCategory);
    }

    @Override
    public ShopCategory findOne(Integer categoryId) {

        return shopCategoryRepository.getById(categoryId);
    }

    @Override
    public List<ShopCategory> findAll() {

        return shopCategoryRepository.findAll();
    }

    @Override
    public List<ShopCategory> findAllByStatus(Integer status) {

        return shopCategoryRepository.findAllByStatus(status);
    }
}
