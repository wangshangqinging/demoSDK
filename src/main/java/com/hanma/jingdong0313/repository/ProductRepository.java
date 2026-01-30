package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
 * NOTE  1. JpaRepository<Product, Integer>
 *      它是 Spring Data JPA 中基础 CRUD 操作的接口，继承自 PagingAndSortingRepository，提供了常用的增删改查方法，无需手动写 SQL。
 * NOTE  2. JpaSpecificationExecutor<Product>
 *      它是 Spring Data JPA 中动态条件查询的接口，用于构建复杂的、动态的查询条件（比如多条件组合、模糊查询、范围查询等），
 *      解决了 JpaRepository 无法灵活拼接条件的问题。
 * NOTE  3.@Repository
 *      标注在类 / 接口上，告诉 Spring 这是负责数据库交互的组件，Spring 会自动扫描并将其纳入 IoC 容器管理（依赖注入），无需手动创建实例。
 *
 *
 * */
@Repository
public interface ProductRepository extends JpaRepository<Product,Integer>, JpaSpecificationExecutor<Product> {
    /**
     *新增时校验：店铺ID+分类+名称是否存在
     */
    boolean existsByShopIdAndTypeAndName(Integer shopId, String type, String name);
    /**
     * 更新时校验：原商铺+原分类+新名称，排除自身
     */
    boolean existsByShopIdAndTypeAndNameAndIdNot(Integer shopId, String type, String name, Integer id);

    /**
     * 查找指定type所有产品
     *
     */
    List<Product> findByType(String type);
    /**
     * 判断指定type是否存在产品
     * @return true-存在，false-不存在
     */
    boolean existsByType(String type);
    /**
     * 查找店铺商品
     */
    List<Product> findByShopId(Integer shopId);

    /**
     * 获取该店铺下的商品
     */
    List<Product> findByShopIdAndTypeInOrderByIdDesc(Integer shopId, List<String> types);

    /**
     * 根据店铺ID统计产品数量
     */
    long countByShopId(Integer shopId);
}
