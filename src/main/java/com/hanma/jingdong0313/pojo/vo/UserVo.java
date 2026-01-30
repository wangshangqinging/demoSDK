package com.hanma.jingdong0313.pojo.vo;

import lombok.Data;

/**
 * 方便接收更新用户的消息
 * */
@Data
public class UserVo {
    private Integer id;
    private String username;
    private String nickname;
    private String mobile;
    private String password;
}
