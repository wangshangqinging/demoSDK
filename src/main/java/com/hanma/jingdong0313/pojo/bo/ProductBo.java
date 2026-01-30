package com.hanma.jingdong0313.pojo.bo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
/**
 * 商品展示bo类
 *
 * */
import java.math.BigDecimal;
@Data
public class ProductBo {
    private Integer id;
    private String name;
    private Integer sales;
    private BigDecimal price;
    private BigDecimal oldPrice;
    // 商品的图片,返回的json字段类型
    @JsonProperty("img_url")
    private String imgUrl;
}
