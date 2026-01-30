package com.hanma.jingdong0313.pojo.dto;

import lombok.Data;
/**
 * 库存进行处理
 * */
@Data
public class CartDTO {
    //商品id
    private Integer productId;
    //商品数量
    private Integer productQuantity;

    public CartDTO(Integer productId, Integer productQuantity) {
        this.productId = productId;
        this.productQuantity = productQuantity;
    }

}
