package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.exception.ProductCategoryException;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.pojo.dto.CategoryProductDTO;
import com.hanma.jingdong0313.service.ProductCategoryService;
import com.hanma.jingdong0313.service.ProductService;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 产品分类控制层
 *
 * */
@RestController
@RequestMapping("/productCategory")
@Slf4j
public class ProductCategoryController {
    @Autowired
    private ProductCategoryService categoryService;

    /**
     * 服务端：
     * 1.根据商铺ID查询产品类型列表，商品添加的时候遍历
     */
    @GetMapping("list")
    public void getTypeListByShopId(@RequestParam Integer shopId, HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            List<ProductCategory> typeList = categoryService.listTypesByShopId(shopId); // 查询对应商铺的类型列表
            jsonObject.put("code", 200);
            jsonObject.put("data", typeList);
        } catch (Exception e) {
            log.error("查询产品类型列表失败", e);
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

        List<ProductCategory> byLikeName=categoryService.findByLikeName(name);

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("code",200);
        jsonObject.put("msg",byLikeName);

        response.getWriter().write(jsonObject.toString());
    }


    /**
     * 服务端：通过id来删除产品分类
     *
     * @param id       产品分类ID
     * @param response 响应对象
     * @throws IOException IO异常
     */
    @GetMapping("delete")
    public void delete(@RequestParam(required = false) Integer id, HttpServletResponse response) throws IOException {
        // 设置返回的编码格式和响应类型
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            // 调用Service的删除方法
           categoryService.deleteProductCategory(id);
            // 删除成功
            jsonObject.put("code", 200);
            jsonObject.put("msg", "删除成功！");
        } catch (IllegalArgumentException e) {
            // 参数错误（如id为空）
            log.error("删除产品分类失败：{}", e.getMessage());
            jsonObject.put("code", 400);
            jsonObject.put("msg", e.getMessage());
        } catch (ProductCategoryException e) {
            // 业务逻辑错误（如分类不存在、分类下有产品）
            log.error("删除产品分类失败：{}", e.getMessage());
            jsonObject.put("code", 400);
            jsonObject.put("msg", e.getMessage());
        } catch (Exception e) {
            // 其他未知错误
            log.error("删除产品分类异常", e);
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
    public ProductCategory update(Integer id) {
        return categoryService.findById(id);
    }
    /**
     * 服务端：
     * 修改或保存
     * */
    @PostMapping("saveUpdate")
    public Map<String, Object> saveUpdate(ProductCategory productCategory) {
        Map<String, Object> result = new HashMap<>();
        try {
            categoryService.save(productCategory);
            result.put("code", 200);
            result.put("msg", "修改成功");
        } catch (Exception e) {
            result.put("code", 500);
            result.put("msg", e.getMessage());
        }
        return result;
    }

    /**
     * mybatis-plus
     * 查所有：http://localhost:8080/jingdong/productCategory/list2
     */
    @GetMapping("/list2")
    public List<CategoryProductDTO> listAll() {
        return categoryService.listAllCategoryWithProduct();
    }

    /**
     * mybatis-plus
     * 按ID查：http://localhost:8080/jingdong/productCategory/list3/1
     *
     */
    @GetMapping("list3/{categoryId}")
    public CategoryProductDTO getById(@PathVariable Integer categoryId) {
        return categoryService.getCategoryWithProductById(categoryId);
    }
}
