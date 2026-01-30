package com.hanma.jingdong0313.pojo.bo;

import com.hanma.jingdong0313.pojo.Product;
import lombok.Data;

import java.util.List;
/**
 * 店铺下的商品分类bo类
 *
 * */
@Data
public class ProductCategoryBo {
    private Integer id;
    private Integer shopId;
    private String name;
    private String type;
    private List<ProductBo> productBoList;
}
