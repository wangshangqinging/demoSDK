package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.exception.ShopCategoryException;
import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.service.ShopCategoryService;
import com.hanma.jingdong0313.service.ShopService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商铺分类控制层
 *
 * */
@RestController
@RequestMapping("/shopCategory")
@Slf4j
public class ShopCategoryController {
    @Autowired
    private ShopCategoryService categoryService;


    /**
     * 服务端：
     * 通过id来删除
     * */
    @GetMapping("delete")
    public void delete(@RequestParam(required = false) Integer id, HttpServletResponse response) throws IOException {
        // 设置返回的编码格式和响应类型
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            // 调用Service的删除方法
            categoryService.deleteShopCategory(id);
            // 删除成功
            jsonObject.put("code", 200);
            jsonObject.put("msg", "删除成功！");
        } catch (IllegalArgumentException e) {
            // 参数错误（如id为空）
            log.error("删除分类失败：{}", e.getMessage());
            jsonObject.put("code", 400);
            jsonObject.put("msg", e.getMessage());
        } catch (ShopCategoryException e) {
            // 业务逻辑错误（如分类下有店铺、分类不存在）
            log.error("删除分类失败：{}", e.getMessage());
            jsonObject.put("code", 400);
            jsonObject.put("msg", e.getMessage());
        } catch (Exception e) {
            // 其他未知错误
            log.error("删除分类异常", e);
            jsonObject.put("code", 500);
            jsonObject.put("msg", "服务器内部错误，请稍后重试！");
        }
        // 输出JSON结果
        response.getWriter().write(jsonObject.toString());
    }

    /**
     * 服务端：
     * 点击修改传值到修改页面
     * */
    @GetMapping("update")
    public ShopCategory update(Integer id) {
        return categoryService.findById(id);
    }
    /**
     * 服务端：
     * 修改或保存
     * */
    @PostMapping("saveUpdate")
    public Map<String, Object> saveUpdate(ShopCategory shopCategory) {
        System.out.println("测试："+shopCategory);
        Map<String, Object> result = new HashMap<>();
        try {
            categoryService.save(shopCategory);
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
     * 模糊查询(边输入边查找)
     */
    @GetMapping("findLike")
    public void findLike(String name,HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");

        List<ShopCategory> byLikeName=categoryService.findByLikeName(name);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg",byLikeName);

        response.getWriter().write(jsonObject.toString());
    }
    /**
     * 服务端：
     * 1.店铺添加的时候用于选择店铺分类
     *
     * */
    @GetMapping("list")
    public void getShopCategoryList(HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            List<ShopCategory> categoryList = categoryService.findAll(); // 查询所有店铺分类
            jsonObject.put("code", 200);
            jsonObject.put("data", categoryList);
        } catch (Exception e) {
            log.error("查询店铺分类列表失败", e);
            jsonObject.put("code", 500);
            jsonObject.put("msg", "服务器内部错误");
        }

        response.getWriter().write(jsonObject.toString());
    }
}
