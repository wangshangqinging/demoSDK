package com.hanma.jingdong0313.pojo.bo;

import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.Shop;
import lombok.Data;

import java.util.List;

/**
 * 用户端：
 * 1.用于主页搜索功能的组装类
 * 2.店铺+商品
 *
 *
 * */
@Data
public class ShopBo {
    // 店铺基本信息
    private Shop shop;
    // 该店铺下匹配关键词的商品集合
    private List<Product> productList;
}
