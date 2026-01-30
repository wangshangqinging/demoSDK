package com.hanma.jingdong0313.bo;

import com.hanma.jingdong0313.pojo.Product;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;
/**
 * app主页店铺极其对应商品组装类
 *
 * */
@Data
public class ProductBo {
    private Integer id;
    private Integer shopId;
    private String name;
    private String type;
    private Integer status;
    //商品的列表
    List<Product> products;

}
