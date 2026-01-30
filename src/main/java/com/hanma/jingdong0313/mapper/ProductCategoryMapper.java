package com.hanma.jingdong0313.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hanma.jingdong0313.pojo.ProductCategory;
import com.hanma.jingdong0313.pojo.dto.CategoryProductDTO;
import io.lettuce.core.dynamic.annotation.Param;


import java.util.List;
/**
 * 1.继承BaseMapper<ProductCategory>：无需写任何方法，BaseMapper已内置CRUD（包括查询所有）
 * 2.对应的.xml文件可以写，也可以不写，主要用于复杂查询等操作
 * 3.该类上加@Mapper // 或在启动类加@MapperScan
 * 4.产品分类（mybatis-plus）
 *
 * */
public interface ProductCategoryMapper extends BaseMapper<ProductCategory> {


    /**
     * 功能1：查询所有分类+商品
     *
     */
    List<CategoryProductDTO> selectAllCategoryWithProduct();

    /**
     * 功能2：按分类ID查分类+商品
     *
     */
    CategoryProductDTO selectCategoryWithProductById(@Param("categoryId") Integer categoryId);


    /**
     * 自写.xml
     * 新增：对应XML中的selectAllCategory方法
     *
     */
    List<ProductCategory> selectAllCategory(@Param("status") Integer status);









    //根据字段新增
//    @Insert("insert into product_category(category_name, category_type) values (#{category_name, jdbcType=VARCHAR}, #{category_type, jdbcType=INTEGER})")
//    int insertByMap(Map<String, Object> map);
//
//    //根据对象新增
//    @Insert("insert into product_category(category_name, category_type) values (#{categoryName, jdbcType=VARCHAR}, #{categoryType, jdbcType=INTEGER})")
//    int insertByObject(ProductCategory productCategory);
//
//    //查询一条记录
//    @Select("select * from product_category where category_type = #{categoryType}")
//    @Results({
//            @Result(column = "category_id", property = "categoryId"),
//            @Result(column = "category_name", property = "categoryName"),
//            @Result(column = "category_type", property = "categoryType")
//    })
//    ProductCategory findByCategoryType(Integer categoryType);
//
//    //查询多条记录
//    @Select("select * from product_category where category_name = #{categoryName}")
//    @Results({
//            @Result(column = "category_id", property = "categoryId"),
//            @Result(column = "category_name", property = "categoryName"),
//            @Result(column = "category_type", property = "categoryType")
//    })
//    List<ProductCategory> findByCategoryName(String categoryName);
//
//    //根据字段更新
//    @Update("update product_category set category_name = #{categoryName} where category_type = #{categoryType}")
//    int updateByCategoryType(@Param("categoryName") String categoryName, @Param("categoryType") Integer categoryType);
//
//    //根据对象更新
//    @Update("update product_category set category_name = #{categoryName} where category_type = #{categoryType}")
//    int updateByObject(ProductCategory productCategory);
//
//    //删除
//    @Delete("delete from product_category where category_type = #{categoryType}")
//    int deleteByCategoryType(Integer categoryType);
}
