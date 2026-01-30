package com.hanma.jingdong0313.pojo.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.hanma.jingdong0313.emums.OrderStatusEnum;
import com.hanma.jingdong0313.emums.PayStatusEnum;
import com.hanma.jingdong0313.pojo.OrderDetail;
import com.hanma.jingdong0313.utils.Date2LongSerializer;
import com.hanma.jingdong0313.utils.EnumUtil;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 用户数据传输对象
 * 订单极其下属订单详情的集合
 *
 * */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderDTO {
    private String orderNo;
    private Integer userId;
    private String userName;
    private String userPhone;
    private String userAddress;
    private String userOpenid;
    private Integer shopId;
    private String shopName;
    private BigDecimal orderAmount;
    private Integer payTime;
    private Integer payStatus;
    private Integer orderStatus;
    //订单详情
    List<OrderDetail> orderDetailList;

    /*创建时间*/
    @JsonSerialize(using = Date2LongSerializer.class)
    private Date createTime;
    /*更新时间*/
    @JsonSerialize(using = Date2LongSerializer.class)
    private Date updateTime;

    // 订单状态枚举
    @JsonIgnore//将该属性忽略
    public OrderStatusEnum getOrderStatusEnum(){
        return EnumUtil.getByCode(orderStatus,OrderStatusEnum.class);
    }
    // 支付状态枚举
    @JsonIgnore//将该属性忽略
    public PayStatusEnum getPayStatusEnum(){
        return EnumUtil.getByCode(payStatus,PayStatusEnum.class);
    }
}
