package com.hanma.jingdong0313.controller;

import com.hanma.jingdong0313.pojo.*;
import com.hanma.jingdong0313.service.*;
import com.hanma.jingdong0313.service.impl.AddressServiceImpl;
import com.hanma.jingdong0313.service.impl.ShopServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
@RestController
@RequestMapping("/sell")
public class SellMainController {
    @Autowired
    private AddressServiceImpl addressService;

    @Autowired
    private ShopCategoryService shopCategoryService;

    @Autowired
    private ShopService shopService;

    @Autowired
    private ProductCategoryService productCategoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    /**
     * 登录主页面跳转
     */
    @GetMapping("/admin")
    public ModelAndView admin(){
        ModelAndView modelAndView=new ModelAndView();
        modelAndView.setViewName("admin");
        return modelAndView;
    }
//    /**
//     * 主页面跳转
//     */
//    @GetMapping("/adminIndex")
//    public ModelAndView adminIndex(){
//        ModelAndView modelAndView=new ModelAndView();
//        modelAndView.setViewName("admin");
//        return modelAndView;
//    }
    /**
     * 地址页面跳转
     */
    @GetMapping("/address")
    public ModelAndView address(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                                @RequestParam(value = "size",required = false,defaultValue = "8") Integer size){
        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<Address> addressPage=addressService.findAll(page, size);
        modelAndView.addObject("addressPage",addressPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("user-address");
        return modelAndView;
    }
    /**
     * 商铺分类页面跳转
     */
    @GetMapping("/shop")
    public ModelAndView shop(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                             @RequestParam(value = "size",required = false,defaultValue = "8") Integer size){

        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<ShopCategory> shopCategoryPage=shopCategoryService.findAll(page, size);
        modelAndView.addObject("shopCategoryPage",shopCategoryPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("shop-category");
        return modelAndView;
    }
    /**
     * 商铺列表页面跳转
     */
    @GetMapping("/shopList")
    public ModelAndView shopList(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                             @RequestParam(value = "size",required = false,defaultValue = "8") Integer size){

        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<Shop> shopPage=shopService.findAllList(page, size);
        modelAndView.addObject("shopPage",shopPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("shop");
        return modelAndView;
    }
    /**
     * 商铺分类页面跳转
     */
    @GetMapping("/product")
    public ModelAndView product(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                             @RequestParam(value = "size",required = false,defaultValue = "8") Integer size){

        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<ProductCategory> productCategoryPage=productCategoryService.findAll(page, size);
        modelAndView.addObject("productCategoryPage",productCategoryPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("product-category");
        return modelAndView;
    }
    /**
     * 商铺分类页面跳转
     */
    @GetMapping("/productList")
    public ModelAndView productList(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                                @RequestParam(value = "size",required = false,defaultValue = "20") Integer size){

        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<Product> productPage=productService.findAllList(page, size);
        modelAndView.addObject("productPage",productPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("product");
        return modelAndView;
    }
    /**
     * 订单页面跳转
     */
    @GetMapping("/order")
    public ModelAndView order(@RequestParam(value = "page",required = false,defaultValue = "1") Integer page,
                                    @RequestParam(value = "size",required = false,defaultValue = "20") Integer size){

        ModelAndView modelAndView=new ModelAndView();
        //获取数据
        Page<Order> orderPage=orderService.findAllList(page, size);
        modelAndView.addObject("orderPage",orderPage);
        //设置页数
        modelAndView.addObject("page",page);
        // 修改要跳转的页面名称（无需后缀）
        modelAndView.setViewName("order");
        return modelAndView;
    }


}
