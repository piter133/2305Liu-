package org.example.yyh;

import org.example.yyh.domain.Product;
import org.example.yyh.mapper.ProductMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LockTests {

    @Autowired
    private ProductMapper productMapper;

    @Test
    public void testConcurrentUpdate() {
//1、⼩李
        Product p1 = productMapper.selectById(1L);
        System.out.println("⼩李取出的价格：" + p1.getPrice());
//2、⼩王
        Product p2 = productMapper.selectById(1L);
        System.out.println("⼩王取出的价格：" + p2.getPrice());
        //3、⼩李将价格加了50元，存⼊了数据库
        p1.setPrice(p1.getPrice() + 50);
        int result1 = productMapper.updateById(p1); System.out.println("⼩李修改结果：" + result1);
//4、⼩王将商品减了30元，存⼊了数据库
        p2.setPrice(p2.getPrice() - 30);
        int result2 = productMapper.updateById(p2); System.out.println("⼩王修改结果：" + result2);
//最后的结果
                Product p3 = productMapper.selectById(1L);
//价格覆盖，最后的结果：70
        System.out.println("最后的结果：" + p3.getPrice());
    }
}
