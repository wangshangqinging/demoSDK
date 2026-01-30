package com.hanma.jingdong0313.repository;

import com.hanma.jingdong0313.pojo.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {
    /**
     * 根据用户名查找用户数据
     * */
    User findByUsername(String username);
}
