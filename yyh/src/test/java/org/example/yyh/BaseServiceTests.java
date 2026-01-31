package org.example.yyh;

import org.example.yyh.domain.TblUser;
import org.example.yyh.mapper.TblUserMapper;
import org.example.yyh.service.TblUserService;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Nested
@SpringBootTest
public class BaseServiceTests {
    //自动注入
    @Autowired
    private TblUserService tblUserService;

    @Autowired
    private TblUserMapper tblUserMapper;

    @Test
    public void testGetCount(){
        long count = tblUserService.count();//通用Sevice进行了封装，底层调用了BaseMapper的count方法
        System.out.println("count:"+count);
    }

    @Test
    public void testList(){
//        List<TblUser> list = tblUserService.list();
//        for(TblUser tblUser:list){
//            System.out.println("tblUser = "+tblUser);

        List<Map<String, Object>> maps = tblUserService.listMaps();
        for (Map<String, Object> map : maps) {
//            System.out.println("map = "+map);
            Object o = map.get("name");
            System.out.println("o = "+o);
        }

    }

    @Test
    public void testUpdate(){
        boolean yyh = tblUserService.save(new TblUser(1L,"yyh", 18, "yyh@163.com"));
        System.out.println("yyh =" + yyh);
    }




    @Test
    public void testSaveBatch(){
// SQL⻓度有限制，海量数据插⼊单条SQL⽆法实⾏，
// 因此MP将批量插⼊放在了通⽤Service中实现，⽽不是通⽤Mapper
        ArrayList<TblUser> users = new ArrayList<>();
        for (int i = 0; i < 5; i++) { TblUser user = new TblUser();
            user.setName("ggg" + i);
            user.setAge(20 + i);
            users.add(user);
        }
//SQL:INSERT INTO t_user ( username, age ) VALUES ( ?, ? )
        boolean saveBatch = tblUserService.saveBatch(users);
        System.out.println("saveBatch = "+saveBatch);
    }

    @Test
    public void testSaveOrUpdate(){
        boolean yyh = tblUserService.saveOrUpdate(new TblUser(10L, "yyh111", 18, "yyh111@163.com"));
        System.out.println("yyh =" + yyh);
    }

    @Test
    public void testRemoveById(){
        boolean yyh = tblUserService.removeById(10L);
        System.out.println("yyh =" + yyh);
    }
}