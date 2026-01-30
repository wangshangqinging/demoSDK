package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.domin.Result;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.service.impl.AddressServiceImpl;
import com.hanma.jingdong0313.utils.ResultUtil;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/address")
public class AddressController {
    @Autowired
    private AddressServiceImpl service;

    /**
     * 服务端（视频）：（暂时不使用）
     * 获取所有地址数据
     */
    @GetMapping("/getAll")
    public ModelAndView getAll(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                               @RequestParam(value = "size",required = false,defaultValue = "8") Integer size){
        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<Address> addressPage=service.findAll(page, size);
        modelAndView.addObject("addressPage",addressPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("test_address/address_update");
        return modelAndView;
    }
    /**
     * 服务端：
     * 通过id来删除
     * */
    @GetMapping("delete")
    public void delete(Integer id, HttpServletResponse response) throws IOException {
//        设置返回的编码的格式
        response.setCharacterEncoding("utf-8");

        service.deleteById(id);
        JSONObject jsonObject=new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg","删除成功！");

        response.getWriter().write(jsonObject.toString());
    }

    /**
     * 服务端：
     * 模糊查询(边输入边查找)
     */
    @GetMapping("findLike")
    public void findLike(String name,HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");

        List<Address> byLikeNama=service.findByLikeName(name);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg",byLikeNama);

        response.getWriter().write(jsonObject.toString());
    }
    /**
     * 服务端(视频)：（暂时不用）
     * 点击修改传值到修改页面
     * */
    @GetMapping("updateCeShi")
    public ModelAndView updateceshi(Integer id){
        ModelAndView modelAndView = new ModelAndView();
        Address address=service.findById(id);
        modelAndView.addObject("address",address);

        modelAndView.setViewName("test_address/address_update");
        return modelAndView;
    }
    /**
     * 服务端：
     * 点击修改传值到修改页面
     * */
    @GetMapping("update")
    public Address update(Integer id) {
        return service.findById(id);
    }
    /**
     * 服务端（视频）：暂时不适用
     * 数据修改
     * */
    @PostMapping("updateAction")
    public String updateAction(Address address){
        service.save(address);
        return "redirect:"+"/address/getAll";
    }
    @PostMapping("saveUpdate")
    @ResponseBody
    public Map<String, Object> saveUpdate(Address address) {
        Map<String, Object> result = new HashMap<>();
        try {
            service.save(address);
            result.put("code", 200);
            result.put("msg", "修改成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", e.getMessage());
        }
        return result;
    }

    /**
     * 用户端
     * 添加地址
     * 测试接口：
     */
    @PostMapping("/addAddress/{userId}")
    public Result<Address> addAddress(@PathVariable("userId") Integer userId,
                                      @Validated Address address, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            throw new SellException(ResultEnum.ADDRESS_PARAMS_ERROR.getCode(),bindingResult.getFieldError().getDefaultMessage());
        }
        Address result = service.add(userId,address);
        if(result == null){
            throw new SellException(ResultEnum.ADDRESS_ADD_ERROR);
        }
        return ResultUtil.success(result);
    }
    /**
     * 用户端
     * 更新地址
     */
    @PostMapping("/updateAddress/{userId}")
    public Result<Address> updateAddress(@PathVariable("userId") Integer userId,
                                         @Validated Address address, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            throw new SellException(ResultEnum.ADDRESS_PARAMS_ERROR.getCode(),bindingResult.getFieldError().getDefaultMessage());
        }
        Address result = service.saveAddress(userId,address);
        if(result == null){
            throw new SellException(ResultEnum.ADDRESS_UPDATE_ERROR);
        }
        return ResultUtil.success(result);
    }
    /**
     * 用户端
     * 获取默认地址
     */
    @GetMapping("/defaultAddress/{userId}")
    public Result<Address> getDefaultAddress(@PathVariable("userId") Integer userId){
        if(userId == null || userId <= 0){
            throw new SellException(ResultEnum.ADDRESS_PARAMS_ERROR);
        }
        Address result = service.getDefault(userId);
        if(result == null){
            throw new SellException(ResultEnum.ADDRESS_EXISIT);
        }
        return ResultUtil.success(result);
    }
    /**
     * 用户端
     * 获取所有地址
     */
    @GetMapping("/listAddress/{userId}")
    public Result<List<Address>> getAddress(@PathVariable("userId") Integer userId){
        if(userId == null || userId <= 0){
            throw new SellException(ResultEnum.ADDRESS_PARAMS_ERROR);
        }
        List<Address> result = service.findAll(userId);
        if(result == null){
            throw new SellException(ResultEnum.ADDRESS_EXISIT);
        }
        return ResultUtil.success(result);
    }
}
