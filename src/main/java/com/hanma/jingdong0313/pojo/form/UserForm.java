package com.hanma.jingdong0313.pojo.form;

import lombok.Data;
import org.hibernate.validator.constraints.NotEmpty;

/**
 * 用户登录提交表单，验证表单
 *
 * */
@Data
public class UserForm {
    @NotEmpty(message = "请填写用户名")
    private String username;
    @NotEmpty(message = "请填写密码")
    private String password;
    @NotEmpty(message = "请填写确认密码")
    private String repassword;
}
