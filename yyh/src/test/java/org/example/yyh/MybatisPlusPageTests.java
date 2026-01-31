package org.example.yyh;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.TblUser;
import org.example.yyh.mapper.TblUserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class MybatisPlusPageTests {
    @Autowired
    private TblUserMapper userMapper;

    @Test
    public void testPage(){
//设置分⻚参数
        Page<TblUser> page = new Page<>(1, 5);
        userMapper.selectPage(page, null);
//获取分⻚数据
        List<TblUser> list = page.getRecords();
        list.forEach(System.out::println);
        System.out.println("当前⻚："+page.getCurrent());
        System.out.println("每⻚显示的条数："+page.getSize());
        System.out.println("总记录数："+page.getTotal());
        System.out.println("总⻚数："+page.getPages());
        System.out.println("是否有上⼀⻚："+page.hasPrevious());
        System.out.println("是否有下⼀⻚："+page.hasNext());
    }
}
