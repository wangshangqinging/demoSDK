package com.hanma.jingdong0313.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import com.hanma.jingdong0313.emums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 商品类
 *
 *
 * */
//jpa
@Entity
@Table(name = "hanma_product")
//NOTE
//    不加 @TableName 时的默认规则
//    MyBatis-Plus 会按照「实体类名转下划线小写」的规则推断数据库表名，核心逻辑：实体类名（驼峰）→ 转下划线 + 全小写 → 作为表名
//mybatis_plus
@TableName("hanma_product")

@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer shopId;
    private String name;
    private Integer sales;
    private BigDecimal price;
    private BigDecimal oldPrice;
    private Integer productStock;
    private String type;
    private String imgUrl;
    private Integer status = StatusEnum.STATUS_YES.getCode();
    private Date createTime;
    private Date updateTime;
//    乐观锁（首选，MyBatis-Plus 一键实现）：给库存表加version字段，扣减时带版本号，保证只有一个请求能扣成功：
//    @Version
//    private Integer version;


}
