package com.hanma.jingdong0313;

import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ProductCategoryMapperTest {
//    @Autowired
//    private ProductCategoryMapper mapper;
//
//    //根据字段新增
//    @Test
//    public void insertByMap() throws Exception {
//        Map<String, Object> map = new HashMap<>();
//        map.put("category_name", "干货炒货");
//        map.put("category_type", "roasted");
//        int result = mapper.insertByMap(map);
//        Assert.assertEquals(1, result);
//    }
//
//    //根据对象新增
//    @Test
//    public void insertByObject() {
//        ProductCategory productCategory = new ProductCategory();
//        productCategory.setName("干货炒货");
//        productCategory.setType("roasted");
//        int result = mapper.insertByObject(productCategory);
//        Assert.assertEquals(1, result);
//    }
//
//    //查询一条记录
//    @Test
//    public void findByCategoryType() {
//        ProductCategory result = mapper.findByCategoryType("roasted");
//        Assert.assertNotNull(result);
//    }
//
//    //查询多条记录
//    @Test
//    public void findByCategoryName() {
//        List<ProductCategory> result = mapper.findByCategoryName("干货炒货");
//        Assert.assertNotEquals(0, result.size());
//    }
//
//    //根据字段更新
//    @Test
//    public void updateByCategoryType() {
//        int result = mapper.updateByCategoryType("干货炒货", "roasted");
//        Assert.assertEquals(1, result);
//    }
//
//    //根据对象更新
//    @Test
//    public void updateByObject() {
//        ProductCategory productCategory = new ProductCategory();
//        productCategory.setName("干货炒货");
//        productCategory.setType("roasted");
//        int result = mapper.updateByObject(productCategory);
//        Assert.assertEquals(1, result);
//    }
//
//    //删除
//    @Test
//    public void deleteByCategoryType() {
//        int result = mapper.deleteByCategoryType("roasted");
//        Assert.assertEquals(1, result);
//    }
}
