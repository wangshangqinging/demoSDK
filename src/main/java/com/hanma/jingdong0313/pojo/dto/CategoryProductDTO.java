package com.hanma.jingdong0313.pojo.dto;

import com.hanma.jingdong0313.pojo.Product;
import com.hanma.jingdong0313.pojo.ProductCategory;
import lombok.Data;

import java.util.List;

/**
 * 1.mybatis-plus测试
 * 2.分类+商品组装后的DTO
 */
@Data
public class CategoryProductDTO extends ProductCategory {
    // 继承分类的所有字段，新增该分类下的商品列表
    private List<Product> productList;
}
