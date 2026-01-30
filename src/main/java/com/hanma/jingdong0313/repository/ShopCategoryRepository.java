package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.ShopCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
 * 商品分类持久层
 *  NOTE @Repository 注解用于标识:数据访问层（DAO 层）的组件，它是@Component的特殊化形式，主要作用有：
 *  NOTE 1.组件扫描：Spring 会自动扫描标注了@Repository的类，并将其纳入 IoC 容器管理，成为 Spring Bean。
 *  NOTE 2.异常转换：结合 Spring 的PersistenceExceptionTranslationPostProcessor，
 *  NOTE 可将数据访问层的异常（如 JDBC、JPA、MyBatis 等的原生异常）转换为 Spring 统一的DataAccessException异常体系，便于统一处理数据访问异常。
 * */

@Repository
public interface ShopCategoryRepository extends JpaRepository<ShopCategory, Integer> {
    /**
     * 用户端：
     * 根据状态获取店铺分类，这里status设置默认值（StatusEnum）
     *
     * */
    List<ShopCategory> findAllByStatus(Integer status);
    /**
     * 服务端：
     * 模糊查询
     */
    List<ShopCategory> findByNameContaining(String name);


}
