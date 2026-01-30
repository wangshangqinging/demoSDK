package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.exception.LoginException;
import com.hanma.jingdong0313.pojo.Admin;
import com.hanma.jingdong0313.repository.AdminRepository;
import com.hanma.jingdong0313.service.AdminService;
import com.hanma.jingdong0313.utils.SaltUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Date;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private AdminRepository adminRepository;

    @Override
    public Admin findUserByName(String name) {
        Admin admin=adminRepository.findByUsername(name);
        return admin;
    }

    @Override
    public void registerAdmin(String username, String password) {
        // 1. 校验用户名是否已存在
        Admin existAdmin = this.findUserByName(username);
        if (existAdmin != null) {
            throw new LoginException("用户名已存在！");
        }

        // 2. 生成8位随机盐（复用之前的SaltUtil工具类）
        String salt = SaltUtil.generateSalt();

        // 3. 密码+盐 MD5加密（和登录逻辑一致）
        String encryptPwd = DigestUtils.md5DigestAsHex((password + salt).getBytes());

        // 4. 封装数据入库
        Admin newAdmin = new Admin();
        newAdmin.setUsername(username);
        newAdmin.setPassword(encryptPwd);
        newAdmin.setSalt(salt); // 必须存盐，否则登录验证失败
        newAdmin.setCreateTime(new Date());
        newAdmin.setUpdateTime(new Date());
        adminRepository.save(newAdmin);
    }
}
