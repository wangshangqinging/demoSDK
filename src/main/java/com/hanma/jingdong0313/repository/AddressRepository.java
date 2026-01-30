package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
/**
 * 地址持久层
 *
 * */
@Repository
public interface AddressRepository extends JpaRepository<Address,Integer> {
    /**
     * 服务端：
     * 模糊查询
     */
    List<Address> findByRealNameContaining(String name);
    /**
     * 用户端：
     * 查询默认地址
     */
    Address findByUserIdAndIsDefault(Integer userid, Integer isDefault);
    /**
     * 用户端：
     * 根据用户ID查询所有地址
     */
    List<Address> findAllByUserId(Integer userid);

}
