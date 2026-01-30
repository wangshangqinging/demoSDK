package com.hanma.jingdong0313.pojo.form;

import lombok.Data;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.Min;

/**
 * 买家订单验证
 *
 * */
@Data
public class OrderForm {
    // 用户id
    @Min(message = "userid必填",value = 1)
    private Integer user_id;
    // 买家姓名
    @NotEmpty(message = "姓名必填")
    private String name;
    // 买家手机号
    @NotEmpty(message = "手机必填")
    private String phone;
    // 买家地址
    @NotEmpty(message = "地址必填")
    private String address;
    // 买家openid
    @NotEmpty(message = "openid必填")
    private String openid;
    // 买家店铺
    @Min(message = "商铺id必填",value = 1)
    private Integer shop_id;
    // 店铺名称必填
    @NotEmpty(message = "店铺名称必填")
    private String shop_name;
    // 购物车不能为空
    @NotEmpty(message = "购物车不能为空")
    private String products;

}
