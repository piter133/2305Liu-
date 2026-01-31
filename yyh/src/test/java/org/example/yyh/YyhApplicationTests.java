package org.example.yyh;

import org.apache.ibatis.executor.BatchResult;
import org.example.yyh.domain.Student;
import org.example.yyh.domain.TblUser;
import org.example.yyh.mapper.TblUserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.*;

@SpringBootTest
 class YyhApplicationTests {
    @Autowired
    private TblUserMapper tblUserMapper;

    @Autowired
    private StudentMapper studentMapper;

    @Test
    void contextLoads() {

    }

    @Test
    public void testStudentMapper(){
//        List<Student> students = studentMapper.selectList(null);
//        for (Student student : students) {
//            System.out.println("student = " + student);
//        }
        //1.新增一条记录
        Student student = new Student(null,202330302066L,"彭锦程","后端",20,"17749680272");
        int result = studentMapper.insert(student);

        System.out.println("result = " + result);
        System.out.println("student.getId():"+student.getStuid());
    }

    @Test
    public void testSelectList() {
        List<TblUser> tblUsers = tblUserMapper.selectList(null);
        for (TblUser tblUser : tblUsers) {  // 统一变量名为tblUser（驼峰命名）
            System.out.println(tblUser);   // 与循环变量保持一致
        }
    }

    @Test
    public void testInsert() {
        TblUser user = new TblUser(null, "张三", 23, "zhangsan@qq.com");
//INSERT INTO user ( id, name, age, email ) VALUES ( ?, ?, ?, ? ) int resul
        TblUser user1 = new TblUser(null, "李四", 24, "lisi@qq.com");
        TblUser user2 = new TblUser(null, "王五", 25, "wangwu@qq.com");
        //int result = userMapper.insert(user);

        //创建一个集合
        List<TblUser> tblUsers = new ArrayList<>();
        tblUsers.add(user1);
        tblUsers.add(user2);
        //批量插入
        List<BatchResult> insert = tblUserMapper.insert(tblUsers);
        System.out.println("受影响⾏数：" + insert);
        System.out.println("id⾃动获取：" + user1.getId());
        System.out.println("id⾃动获取：" + user2.getId());
    }

    @Test
    public void testDeleteById(){
    //通过id删除⽤户信息
    //DELETE FROM user WHERE id=?
        int result =tblUserMapper.deleteById(1958044321601667073L );
        System.out.println("受影响⾏数："+result);
    }

    @Test
    public void testDeleteBatchIds(){
    //通过多个id批量删除
    //DELETE FROM user WHERE id IN ( ? , ? , ? )
        List<Long> idList = Arrays.asList(1957997966309056514L, 1957985196846919682L, 1957997967001116674L);
        int result = tblUserMapper.deleteBatchIds(idList);
        System.out.println("受影响⾏数："+result);
    }

    @Test
    public void testDeleteByMap(){
        //根据map集合中所设置的条件删除记录
        //DELETE FROM user WHERE name = ? AND age = ?
        Map<String, Object> map = new HashMap<>();
        map.put("age", 23);
        map.put("name", "张三");
        int result = tblUserMapper.deleteByMap(map);
        System.out.println("受影响⾏数："+result);
    }
    
    @Test
    public void testUpdateById(){
        TblUser user = new TblUser(1957998314495012865L, "admin", 22,null );
        //UPDATE user SET name=?, age=? WHERE id=?
        int result = tblUserMapper.updateById(user);
        System.out.println("受影响⾏数："+result);
    }

    @Test
    public void testSelectById(){
    //根据id查询⽤户信息
    //SELECT id,name,age,email FROM user WHERE id=?
        TblUser user = tblUserMapper.selectById(1957998314495012865L);
        System.out.println(user);
    }


    @Test
    public void testSelectBatchIds(){
    //根据多个id查询多个⽤户信息
    //SELECT id,name,age,email FROM user WHERE id IN ( ? , ? )
        List<Long> idList = Arrays.asList(1957998314495012865L, 1957998315233210369L);
            List<TblUser> list = tblUserMapper.selectBatchIds(idList);
//          list.forEach(System.out::println);
        for (TblUser tblUser : list){
            System.out.println(tblUser);
        }
    }


    @Test
    public void testSelectByMap(){
//通过map条件查询⽤户信息
//SELECT id,name,age,email FROM user WHERE name = ? AND age = ?
        Map<String, Object> map = new HashMap<>();
        map.put("age", 22);
        map.put("name", "admin");
        List<TblUser> list = tblUserMapper.selectByMap(map);
        list.forEach(System.out::println);

    }
/**
 * 测试insertOrUpdate
 */
    @Test
    public void testInsertOrUpdate(){
        TblUser user = new TblUser(1958044494230740993L, "陈浔", 20, "chenxun@qq.com");
//        TblUser user = new TblUser(1958044494230740993L, 26, "chenxun@qq.com");
        boolean result = tblUserMapper.insertOrUpdate(user);
        System.out.println("result:"+result);
    }


}
