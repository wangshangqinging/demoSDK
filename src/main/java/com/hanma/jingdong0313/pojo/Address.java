package com.hanma.jingdong0313.pojo;

import com.hanma.jingdong0313.emums.DefaultEnum;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.Proxy;
import org.hibernate.validator.constraints.NotEmpty;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
@Entity
@Table(name = "hanma_address")
@Data
@Proxy(lazy = false)
@Component
public class Address {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;
        private Integer userId;
        @NotEmpty(message = "姓名不能为空")
        private String realName;
        @NotEmpty(message = "手机不能为空")
        private String mobile;
        @NotEmpty(message = "省不能为空")
        private String city;
        @NotEmpty(message = "市不能为空")
        private String area;
        @NotEmpty(message = "区域不能为空")
        private String house;
        private Integer isDefault= DefaultEnum.DEFAULT_NO.getCode();;
        private String createTime;
        private String updateTime;


}
