package com.hanma.jingdong0313.pojo;

import com.hanma.jingdong0313.emums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * 店铺分类
 *
 * */
@Entity            //NOTE 用于标识这是一个持久化实体类
@Table(name = "hanma_shop_category")
@Data              //NOTE Lombok 注解用于生成常用的方法（getter、setter、toString、equals、hashCode 等）
public class ShopCategory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    // 分类名称
    private String name;
    // 图片logo
    private String imgUrl;
    // 启用状态:属性加入默认值
    private Integer status= StatusEnum.STATUS_YES.getCode();
//    @Column(name = "create_time") // 数据库字段名（若为下划线命名）
    private Date createTime;
//    @Column(name = "update_time")
    private Date updateTime;

}
