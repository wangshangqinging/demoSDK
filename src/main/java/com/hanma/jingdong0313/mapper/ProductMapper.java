package com.hanma.jingdong0313.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hanma.jingdong0313.pojo.Product;
import io.lettuce.core.dynamic.annotation.Param;

import java.util.List;

/**
 * 1.继承BaseMapper<ProductCategory>：无需写任何方法，BaseMapper已内置CRUD（包括查询所有）
 * 2.对应的.xml文件可以写，也可以不写，主要用于复杂查询等操作
 * 3.该类上加@Mapper // 或在启动类加@MapperScan
 * 4.产品类（mybatis-plus）
 *
 * */
public interface ProductMapper extends BaseMapper<Product> {


    // 对应 XML 中 selectAllProduct 方法
    List<Product> selectAllProduct(@Param("status") Integer status);

    // 对应 XML 中 selectProductByType 方法（多参数需加 @Param）
    List<Product> selectProductByType(
            @Param("type") String type,
            @Param("status") Integer status,
            @Param("shopId") Integer shopId
    );

    // 对应 XML 中 updateProductStock 方法
    int updateProductStock(
            @Param("productId") Integer productId,
            @Param("stock") Integer stock
    );

}
