package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.domin.Result;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.emums.StateEnum;
import com.hanma.jingdong0313.emums.StatusEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.exception.ShopCategoryException;
import com.hanma.jingdong0313.exception.ShopException;
import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.service.ShopCategoryService;
import com.hanma.jingdong0313.service.ShopService;
import com.hanma.jingdong0313.utils.ResultUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商铺控制层
 *
 * */
@RestController
@RequestMapping("/shop")
@Slf4j
public class ShopController {
    @Autowired
    private ShopCategoryService categoryService;

    @Autowired
    private ShopService shopService;
    /**
     * 服务端：
     * 1.产品分类添加的时候用于选择店铺
     * 2.商品添加的时候用于选择店铺
     *
     * */
    @GetMapping("list")
    public void getShopList(HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            List<Shop> shopList = shopService.findAll(); // 查询所有店铺分类
            jsonObject.put("code", 200);
            jsonObject.put("data", shopList);
        } catch (Exception e) {
            log.error("查询店铺分类列表失败", e);
            jsonObject.put("code", 500);
            jsonObject.put("msg", "服务器内部错误");
        }

        response.getWriter().write(jsonObject.toString());
    }
    /**
     * 服务端：
     * 模糊查询(边输入边查找)
     */
    @GetMapping("findLike")
    public void findLike(String name,HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");

        List<Shop> byLikeName=shopService.findByLikeName(name);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg",byLikeName);

        response.getWriter().write(jsonObject.toString());
    }
    /**
     * 服务端：
     * 点击修改传值到修改页面
     * */
    @GetMapping("update")
    public Shop update(Integer id) {
        return shopService.findById(id);
    }
    /**
     * 服务端：
     * 修改或保存
     * */
    @PostMapping("saveUpdate")
    public Map<String, Object> saveUpdate(Shop shop) {

        Map<String, Object> result = new HashMap<>();
        try {
            shopService.save(shop);
            result.put("code", 200);
            result.put("msg", "修改成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", e.getMessage());
        }
        return result;
    }
    /**
     * 服务端：
     * 通过店铺id来删除（店铺下面有产品不可删除）
     * */
    @GetMapping("delete")
    public void delete(@RequestParam(required = false) Integer id, HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            shopService.deleteShop(id); // 调用ShopService的删除方法
            jsonObject.put("code", 200);
            jsonObject.put("msg", "删除成功！");
        } catch (IllegalArgumentException e) {
            log.error("删除店铺失败：{}", e.getMessage());
            jsonObject.put("code", 400);
            jsonObject.put("msg", e.getMessage());
        } catch (ShopException e) {
            log.error("删除店铺失败：{}", e.getMessage());
            jsonObject.put("code", 400);
            jsonObject.put("msg", e.getMessage());
        } catch (Exception e) {
            log.error("删除店铺异常", e);
            jsonObject.put("code", 500);
            jsonObject.put("msg", "服务器内部错误，请稍后重试！");
        }
        response.getWriter().write(jsonObject.toString());
    }
    /**
     * 用户端首页展示：
     * 商铺分类调取接口
     * 前端页面数据的展示
     * 测试接口：http://127.0.0.1:8080/jingdong/shop/cateGory
     * */
    @GetMapping("/cateGory")
    public Result<ShopCategory> getCategorys(){
        List<ShopCategory> categoryList = categoryService.findAllByStatus(StatusEnum.STATUS_YES.getCode());
        if(categoryList.isEmpty()){
            throw new SellException(ResultEnum.SHOPCATEGORY_NOT_EXIST);
        }
        return ResultUtil.success(categoryList);
    }
    /**
     * 用户端首页展示：
     * 热门店铺
     * 测试接口：http://127.0.0.1:8080/jingdong/shop/hotShops
     *
     * */
    @GetMapping("/hotShops")
    public Result<List<Shop>> getHotShops(
            @RequestParam(name = "start", defaultValue = "1") Integer start,
            @RequestParam(name = "page", defaultValue = "10") Integer page
    ){
        // NOTE Pageable：是 Spring Data JPA 提供的分页接口，用于封装分页参数（页码、每页条数、排序规则等），是分页查询的核心参数。
        // NOTE PageRequest.of(int page, int size)：是Pageable接口的实现类PageRequest的静态工厂方法，用于创建分页请求对象：
        // NOTE start-1：这里的start是前端传入的 “页码”（通常前端页码从 1 开始，比如第 1 页、第 2 页），而 Spring Data JPA 的页码从 0 开始，因此需要减 1 做页码转换，否则会出现 “第 1 页查不到数据、第 2 页查第 1 页数据” 的分页错位问题。
        // NOTE page：变量名命名不够规范（建议改为size），实际代表每页显示的记录数，即前端传入的 “每页条数” 参数。
        Pageable pageable = PageRequest.of(start-1, page);
        // NOTE Page<Shop>：是 Spring Data JPA 提供的分页结果封装类，包含分页的核心信息：
        // NOTE 1.getContent()：当前页的实体数据列表（List<Shop>）。
        // NOTE 2.getTotalElements()：总记录数。
        // NOTE 3.getTotalPages()：总页数。
        // NOTE 4.getNumber()：当前页码（从 0 开始）。
        // NOTE 5.getSize()：每页条数。
        Page<Shop> shopPage = shopService.findAllByState(pageable, StateEnum.STATE_YES.getCode());
        if(shopPage.getContent().isEmpty()){
            throw new SellException(ResultEnum.SHOP_NOT_EXIST);
        }
        return ResultUtil.success(shopPage.getContent());
    }

    /**
     * 用户端首页展示：
     * 对应店铺获取单个店铺信息
     * 测试接口：http://127.0.0.1:8080/jingdong/shop/shopMessage/1
     * 注意热部署
     */
    @GetMapping("/shopMessage/{id}")
    public Result<Shop> getShop(@PathVariable("id") Integer id){
        Shop shop = shopService.findOne(id);
        if(shop == null){
            throw new SellException(ResultEnum.SHOP_NOT_EXIST);
        }
        return ResultUtil.success(shop);
    }
}
