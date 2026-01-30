package com.hanma.jingdong0313.service.impl;

import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.User;
import com.hanma.jingdong0313.pojo.form.UserForm;
import com.hanma.jingdong0313.pojo.vo.UserVo;
import com.hanma.jingdong0313.repository.UserRepository;
import com.hanma.jingdong0313.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Random;

@Service
@Slf4j
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository repository;

    @Override
    public User save(User user) {
        return repository.save(user);
    }

    @Override
    public User findOne(Integer id) {
        return repository.getById(id);
    }

    @Override
    public Page<User> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    //注册用户
    public User userRegister(UserForm userForm) {
        //判断密码是否一致
        if(!userForm.getPassword().equals(userForm.getRepassword())){
            log.error("[登录注册] 参数不正确, userForm={}", userForm);
            throw new SellException(ResultEnum.USER_PASSW0RD_DISCORDANT);
        }
        //查询用户是否注册
        User result = repository.findByUsername(userForm.getUsername());
        if(result != null){
            log.error("[登录注册] 该用户不存在",userForm.getUsername());
            throw new SellException(ResultEnum.USER_EXIST_NO);
        }
        //保存登录信息
        User user = new User();
        user.setUsername(userForm.getUsername());
        user.setPassword(DigestUtils.md5DigestAsHex(userForm.getPassword().getBytes()));//加密
        user.setNumbers(getNumbers());//设置编号
        user = repository.save(user);
        return user;
    }

    @Override
    public User checkLogin(String username, String password) {
        //查询用户是否存在
        User user = repository.findByUsername(username);
        if(user == null){
            log.error("[登录注册] 该用户不存在",username);
            throw new SellException(ResultEnum.USER_EXIST_NO);
        }
        //校验密码是否正确
        String passwordMD5 = DigestUtils.md5DigestAsHex(password.getBytes());
        if(!user.getPassword().equals(passwordMD5)){
            log.error("[登录注册] 用户密码不正确",password);
            throw new SellException(ResultEnum.USER_PASSWORD_ERROR);
        }
        return user;
    }

    @Override
    public User saveUser(Integer id, UserVo userVo) {
        //查询用户是否存在
        User user = repository.getById(id);
        if(user == null){
            log.error("[登录注册] 该用户不存在");
            throw new SellException(ResultEnum.USER_EXIST_NO);
        }
        //查询用户是否存在，防止重复
        if(!user.getUsername().equals(userVo.getUsername())){
            log.error("[登录注册] 用户请求不合法");
            throw new SellException(ResultEnum.USER_REQUEST_ERROR);
        }
        //保存用户信息
        BeanUtils.copyProperties(userVo,user);
        user.setPassword(DigestUtils.md5DigestAsHex(userVo.getPassword().getBytes()));
        User result = repository.save(user);
        return result;
    }
    //设置用户ID编号
    private synchronized String getNumbers(){
        Random random = new Random();
        Integer number = random.nextInt(980000) + 100000;
        return String.valueOf(System.currentTimeMillis()).substring(0,6) + String.valueOf(number);
    }
}
