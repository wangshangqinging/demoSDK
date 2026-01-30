package com.hanma.jingdong0313.pojo;

import com.hanma.jingdong0313.emums.StatusEnum;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
/**
 * 用户类
 *
 * */
@Entity
@Table(name = "hanma_user")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String username;
    private String password;
    private String numbers;
    private String nickname;
    private String mobile;
    private BigDecimal money;
    private Integer coupons;
    private BigDecimal gold;
    private BigDecimal iou;
    private Integer status = StatusEnum.STATUS_YES.getCode();
}
