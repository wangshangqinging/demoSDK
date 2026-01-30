package com.hanma.jingdong0313.repository;


import com.hanma.jingdong0313.pojo.Admin;
import com.hanma.jingdong0313.pojo.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Admin,Integer> {
    /**
     * 根据用户名查找用户数据
     * */
    Admin findByUsername(String username);
}
