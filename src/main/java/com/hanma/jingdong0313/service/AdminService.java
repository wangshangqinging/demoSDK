package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.Admin;
/**
 * 管理员义务接口
 *
 * */

public interface AdminService {
    /**
     * 管理员新增方法
     * */
    Admin findUserByName(String name);
    /**
     * 管理员注册方法
     */
    void registerAdmin(String username, String password);
}
