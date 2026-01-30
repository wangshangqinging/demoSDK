package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.bo.ProductBo;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ProductBoService {
    /**
     *  获取店铺极其对应分类的商品的业务
     *
     * */
    List<ProductBo> getProduct(Integer shopId);
}
