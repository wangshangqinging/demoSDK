package com.hanma.jingdong0313.pojo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Proxy;

import java.math.BigDecimal;
/**
 * 订单细节类
 *
 * */
@Data
@Table(name = "hanma_order_detail")
@Proxy(lazy = false)
@Entity
public class OrderDetail {
    @Id
    private String detailId;
    private String orderNo;
    private Integer productId;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private String imgUrl;

}
