package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.exception.ShopException;
import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.repository.ProductCategoryRepository;
import com.hanma.jingdong0313.repository.ProductRepository;
import com.hanma.jingdong0313.repository.ShopRepository;
import com.hanma.jingdong0313.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopServiceImpl implements ShopService {
    @Autowired
    private ShopRepository shopRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductCategoryRepository productCategoryRepository; // 产品分类表的持久层对象

    @Override
    public List<Shop> findByLikeName(String name) {
        List<Shop> shop = shopRepository.findByNameContaining(name);
        return shop;
    }

    @Override
    public Shop findById(Integer id) {
        Shop shop=shopRepository.findById(id).orElse(null);
        return shop;
    }

    @Override
    public void deleteShop(Integer id) {
        // 1. 校验ID是否为空
        if (id == null) {
            throw new IllegalArgumentException("店铺ID不能为空");
        }
        // 2. 校验店铺是否存在
        Shop shop = shopRepository.findById(id).orElse(null);
        if (shop == null) {
            throw new ShopException("店铺不存在");
        }
        // 3. 校验该店铺下是否有产品
        long productCount = productRepository.countByShopId(id); // 需在ProductRepository中定义该查询方法
        if (productCount > 0) {
            throw new ShopException("该店铺下存在产品，无法删除");
        }
        // 4. 校验该店铺下是否有产品分类
        long productCategoryCount = productCategoryRepository.countByShopId(id); // 新增产品分类表的统计方法
        if (productCategoryCount > 0) {
            throw new ShopException("该店铺下存在产品分类，无法删除");
        }
        // 5. 执行删除操作
        shopRepository.delete(shop);
    }

    @Override
    public Page<Shop> findAllList(Integer page, Integer size) {
        Page<Shop> shopPage= shopRepository.findAll(PageRequest.of(page-1,size));

        return shopPage;
    }

    @Override
    public Shop save(Shop shop) {
        return shopRepository.save(shop);
    }

    @Override
    public Shop findOne(Integer id) {
        return shopRepository.getById(id);
    }

    @Override
    public List<Shop> findAll() {
        return shopRepository.findAll();
    }

    @Override
    public Page<Shop> findAll(Pageable pageable) {
        return shopRepository.findAll(pageable);
    }

    @Override
    public Page<Shop> findAllByState(Pageable pageable, Integer state) {
        return shopRepository.findAllByStateOrderByIdDesc(pageable, state);
    }
}
