package com.hanma.jingdong0313;

import com.hanma.jingdong0313.pojo.ShopCategory;
import com.hanma.jingdong0313.repository.ShopCategoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
@Slf4j
public class ShopCategoryRepositoryTest {
    @Autowired
    private ShopCategoryRepository repository;

    // 增加记录
    @Test
    public void addTest(){
        ShopCategory shopCategory = new ShopCategory();
        shopCategory.setName("签到");
        shopCategory.setImgUrl("http://webapi.hanmweilai.com/public/static/images/签到.png");
        repository.save(shopCategory);
    }

    // 修改记录
    @Test
    public void saveTest(){
        ShopCategory shopCategory = new ShopCategory();
        shopCategory.setId(1);
        shopCategory.setName("超市");
        shopCategory.setImgUrl("http://webapi.hanmweilai.com/public/static/images/超市.png");
        repository.save(shopCategory);
    }

    // 查询记录
    @Test
    public void selectTest(){
        List<ShopCategory> result = repository.findAll();
        log.info("result={}",result);
    }

    // 查询记录
    @Test
    public void selectByStatusTest(){
        List<ShopCategory> result = repository.findAllByStatus(1);
        log.info("result={}",result);
    }
}
