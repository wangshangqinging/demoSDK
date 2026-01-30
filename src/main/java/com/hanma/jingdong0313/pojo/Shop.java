package com.hanma.jingdong0313.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.hanma.jingdong0313.emums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Proxy;

import java.math.BigDecimal;

/**
 * 店铺类
 *
 * */
@Data
@Table(name = "hanma_shop")
@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // 添加@JsonIgnoreProperties注解，避免序列化懒加载代理字段：
public class Shop {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer cateId;
    private String name;
    private Integer sales;
    private Integer expressLimit;
    private BigDecimal expressPrice;
    /**
     * 这个错误的核心原因是：MySQL 中索引的最大长度限制（默认 InnoDB 引擎下，索引键长度最大为 1000 字节），
     * 而hanma_product_category表的type字段被设置为varchar(255)且可能被用于索引（如主键、唯一键或普通索引），
     * 当字符集为utf8mb4时（每个字符占 4 字节），255*4=1020字节，超过了 1000 字节的限制，导致 DDL 执行失败。
     * */
    @Column(name = "`desc`")
    private String desc;
    private String imgUrl;
    private Integer state;
    private Integer status = StatusEnum.STATUS_YES.getCode();

}
