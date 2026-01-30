package com.hanma.jingdong0313.controller;

import com.alibaba.fastjson.JSONObject;
import com.hanma.jingdong0313.bo.ProductBo;
import com.hanma.jingdong0313.domin.Result;
import com.hanma.jingdong0313.emums.ResultEnum;
import com.hanma.jingdong0313.emums.StatusEnum;
import com.hanma.jingdong0313.exception.SellException;
import com.hanma.jingdong0313.exception.ShopException;
import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.Shop;
import com.hanma.jingdong0313.pojo.bo.ProductCategoryBo;
import com.hanma.jingdong0313.pojo.bo.ShopBo;
import com.hanma.jingdong0313.service.ProductBoService;
import com.hanma.jingdong0313.service.ProductCategoryService;
import com.hanma.jingdong0313.service.ProductService;
import com.hanma.jingdong0313.service.ShopService;
import com.hanma.jingdong0313.utils.ResultUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 商品控制层
 *
 * */
@RestController
@RequestMapping("/product")
@Slf4j
public class ProductController {
    @Autowired
    private ProductBoService service;
    @Autowired
    private ShopService shopService;
    @Autowired
    private ProductService productService;

    @Autowired
    private ProductCategoryService categoryService;

    /**
     * 服务端：
     * 点击修改传值到修改页面
     * */
    @GetMapping("update")
    public Product update(Integer id) {
        return productService.findById(id);
    }
    /**
     * 服务端：
     * 修改或保存
     * */
    @PostMapping("saveUpdate")
    public Map<String, Object> saveUpdate(Product product) {

        Map<String, Object> result = new HashMap<>();
        try {
            productService.save(product);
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
     * 通过产品id来删除
     * */
    @GetMapping("delete")
    public void delete(@RequestParam(required = false) Integer id, HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("utf-8");
        response.setContentType("application/json;charset=utf-8");
        JSONObject jsonObject = new JSONObject();

        try {
            productService.deleteProduct(id);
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
     * 用户端（视频）：
     * 第一种：通过店铺id获得店铺商品分类及其商品的集合（视频）
     * 点击店铺获取数据
     * 测试接口：http://127.0.0.1:8080/jingdong/product/getAll/1
     * */
    @GetMapping("/getAll/{id}")
    public Result<ProductBo> getAll(@PathVariable("id") Integer id){

        if(id==null){
            return ResultUtil.error(5003,"id不能为空");
        }

        List<ProductBo> product=service.getProduct(id);

        return ResultUtil.success(product);
    }

    /**
     * 用户端（自写）：
     * 第二种：（获取店铺的商品分类的商品返回对应商铺的）
     * 测试接口：http://127.0.0.1:8080/jingdong/product/product/1
     *
     * */
    @GetMapping("/product/{shop_id}")
    public Result<List<ProductCategoryBo>> getProductsByShopId(@PathVariable("shop_id") Integer shopId) {
        Shop shop = shopService.findOne(shopId);
        if (shop == null) {
            throw new SellException(ResultEnum.SHOP_NOT_EXIST);
        }
        List<ProductCategoryBo> productCategoryBos = productService.findByShopId(shopId);
        if (productCategoryBos.isEmpty()) {
            throw new SellException(ResultEnum.PRODUCT_NOT_EXIST);
        }
        return ResultUtil.success(productCategoryBos);
    }
    /**
     * 用户端：
     * 获取店铺的商品分类
     * 测试接口：http://127.0.0.1:8080/jingdong/product/productCategory?shopId=1
     *
     * */
    @GetMapping("/productCategory")
    public Result<List<ProductCategory>> getCategories(
            @RequestParam("shopId") Integer shopId
    ){
        List<ProductCategory> categoryList = categoryService.findByStatus(shopId, StatusEnum.STATUS_YES.getCode());
        if(categoryList.isEmpty()){
            throw new SellException(ResultEnum.PRODUCTCATEGORY_NOT_EXIST);
        }
        return ResultUtil.success(categoryList);
    }
    /**
     * 用户端首页搜索：
     * 搜索店铺+商品接口
     * @param keyword 搜索关键词
     * @return 组装后的ShopBo列表
     * 测试接口：http://localhost:8080/jingdong/product/search?keyword=苹果
     */
    @GetMapping("/search")
    public List<ShopBo> search(@RequestParam String keyword) {
        return productService.searchShopAndProductByKeyword(keyword);
    }
}
