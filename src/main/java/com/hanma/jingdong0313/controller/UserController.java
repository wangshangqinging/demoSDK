package com.hanma.jingdong0313.controller;

import com.hanma.jingdong0313.domin.Result;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.User;
import com.hanma.jingdong0313.pojo.form.UserForm;
import com.hanma.jingdong0313.pojo.vo.UserVo;
import com.hanma.jingdong0313.service.UserService;
import com.hanma.jingdong0313.utils.ResultUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * 用户控制层
 *
 * */
@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 注册用户
     *
     */
    @PostMapping("/register")
    public Result<User> userRegister(@Valid UserForm userForm, BindingResult bindingResult){
        //校验form参数
        if(bindingResult.hasErrors()){
            log.error("[登录注册] 参数不正确, userForm={}",userForm);
            throw new SellException(ResultEnum.USER_PARAMS_ERROR.getCode(),bindingResult.getFieldError().getDefaultMessage());
        }
        User user = userService.userRegister(userForm);
        if(user == null){
            log.error("[登录注册] 用户注册失败",userForm.getUsername());
            throw new SellException(ResultEnum.USER_REGISTER_ERROR);
        }
        return ResultUtil.success(user);
    }

    /**
     * 用户登录
     *
     */
    @PostMapping("/login")
    public Result<User> checklogin(@RequestParam("username") String username,
                                   @RequestParam("password") String password){
        if(username == null || "".equals(username)){
            throw new SellException(ResultEnum.USER_PARAMS_ERROR);
        }
        if(password == null || "".equals(password)){
            throw new SellException(ResultEnum.USER_PARAMS_ERROR);
        }
        User user = userService.checkLogin(username, password);
        return ResultUtil.success(user);
    }
    /**
     * 用户修改
     *
     */
    @PostMapping("/saveUser/{id}")
    public Result<User> saveUser(@PathVariable("id") Integer id, UserVo userVo) {
        if (id == null || id <= 0) {
            throw new SellException(ResultEnum.USER_PARAMS_ERROR);
        }
        if (userVo == null) {
            throw new SellException(ResultEnum.USER_PARAMS_ERROR);
        }
        User user = userService.saveUser(id, userVo);
        if (user == null) {
            log.error("[登录注册] 用户注册失败", user.getUsername());
            throw new SellException(ResultEnum.USER_REGISTER_ERROR);
        }
        return ResultUtil.success(user);
    }

}
