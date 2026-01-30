package com.hanma.jingdong0313.pojo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.hanma.jingdong0313.emums.OrderStatusEnum;
import com.hanma.jingdong0313.emums.PayStatusEnum;
import com.hanma.jingdong0313.utils.Date2LongSerializer;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Proxy;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单类
 *
 * */
@Data
@Table(name = "hanma_order")
@Proxy(lazy = false)
@Entity
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Order {
    @Id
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
    private Integer payStatus = PayStatusEnum.WAIT.getCode();
    private Integer orderStatus = OrderStatusEnum.NEW.getCode();

//    /*创建时间*/
//    @JsonSerialize(using = Date2LongSerializer.class)
    private Date createTime;
//    /*更新时间*/
//    @JsonSerialize(using = Date2LongSerializer.class)
    private Date updateTime;
}
