package com.hanma.jingdong0313.pojo;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

/**
 * 管理员类
 *
 * */
@Entity
@Table(name = "hanma_admin")
@Data
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String username;

    private String password; // 存储MD5(密码+盐)后的结果
    private String salt; // 存储随机生成的盐

    private Date createTime;
    private Date updateTime;


}
