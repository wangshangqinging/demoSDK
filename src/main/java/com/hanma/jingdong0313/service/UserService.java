package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.User;
import com.hanma.jingdong0313.pojo.form.UserForm;
import com.hanma.jingdong0313.pojo.vo.UserVo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


public interface UserService {
    User save(User user);
    User findOne(Integer id);
    Page<User> findAll(Pageable pageable);
    /**
     * 注册用户
     * */
    User userRegister(UserForm userForm);
    /**
     * 用户登录
     * */
    User checkLogin(String username,String password);
    /**
     * 更新用户
     * */
    User saveUser(Integer id, UserVo userVo);
}
