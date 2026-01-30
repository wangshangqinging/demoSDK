package com.hanma.jingdong0313.service;

import com.hanma.jingdong0313.pojo.Address;
import com.hanma.jingdong0313.pojo.dto.CartDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * 用户地址持久层
 *
 * */
public interface AddressService {
    /**
     * 服务端：
     * 查找所有地址
     * */
    List<Address> findAll();
    /**
     * 服务端：
     * 查找所有地址(分页)
     * */
    Page<Address> findAll(Integer page, Integer size);
    /**
     * 服务端：
     * 通过id删除地址
     */
    void deleteById(Integer id);
    /**
     * 服务端：
     * 模糊查询
     *
     */
    List<Address> findByLikeName(String name);
    /**
     * 服务端：
     * 根据id查找地址
     */
    Address findById(Integer id);
    /**
     * 服务端：
     * 修改地址
     */
    void save(Address address);

    /**
     * 用户端：
     * 添加地址
     */
    Address add(Integer userId,Address address);
    /**
     * 用户端：
     * 更新地址
     */
    Address saveAddress(Integer userId,Address address);
    /**
     * 用户端：
     * 获取默认地址
     */
    Address getDefault(Integer userId);
    /**
     * 用户端：
     * 获取所有地址
     */
    List<Address> findAll(Integer userId);


}
