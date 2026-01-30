package com.hanma.jingdong0313.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hanma.jingdong0313.emums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

/**
 * 商品分类
 *
 * */
//jpa
@Entity
@Table(name = "hanma_product_category")

//mybatis_plus
@TableName("hanma_product_category")

@Data
public class ProductCategory{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer shopId;
    private String name;
    @Column(length = 100)
    private String type;
    private Integer status = StatusEnum.STATUS_YES.getCode();

    private Date createTime;
    private Date updateTime;

}
