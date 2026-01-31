package org.example.yyh;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.example.yyh.domain.TblUser;
import org.example.yyh.mapper.TblUserMapper;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Map;

@SpringBootTest
public class WrapperTest {

    @Autowired
    private TblUserMapper userMapper;

    @Test
    public void test01(){
//查询⽤户名包含a，年龄在20到30之间，并且邮箱不为null的⽤户信息
//SELECT id,username AS name,age,email,is_deleted FROM t_user WHERE is_deleted=0 AND (username LIKE ? AND age BETWEEN ? AND ? AND email IS NOT NULL)
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("user_name", "张三")//模糊查询
                .eq(false,"age", 20)
//                .between("age", 20, 30)//年龄在20到30之间
                .isNotNull("email");//邮箱不为null
        List<TblUser> list = userMapper.selectList(queryWrapper);//查询所有
        list.forEach(System.out::println);
    }

    @Test
    public void test02(){
//按年龄降序查询⽤户，如果年龄相同则按id升序排列
//SELECT id,username AS name,age,email,is_deleted FROM t_user WHERE is_deleted=0 ORDER BY age DESC,id ASC
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>(); queryWrapper
                .orderByDesc("age")
                .orderByAsc("id");
        List<TblUser> users = userMapper.selectList(queryWrapper);
        users.forEach(System.out::println);
    }

    @Test
    public void test03(){
    //删除email为空的⽤户
    //DELETE FROM t_user WHERE (email IS NULL)
        QueryWrapper<TblUser> queryWrapper= new QueryWrapper<>();
        queryWrapper.isNull("email");
        //条件构造器也可以构建删除语句的条件
        int result = userMapper.delete(queryWrapper);
        System.out.println("受影响的⾏数：" + result);
    }

//    @Test
//    public void test04() {
//        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
////将（年龄⼤于20并且⽤户名中包含有a）或邮箱为null的⽤户信息修改
////UPDATE t_user SET age=?, email=? WHERE (username LIKE ? AND age > ? OR email IS NULL)
//        queryWrapper
//                .like("user_name", "ggg")
//                .gt("age", 20)
//                .or()
//                .isNull("email");
//        TblUser user = new TblUser(); user.setAge(18);
//        user.setEmail("user@atguigu.com");
//        int result = userMapper.update(user, queryWrapper);
//        System.out.println("受影响的⾏数：" + result);
//    }


    @Test
    public void test04() {
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
//将⽤户名中包含有a并且（年龄⼤于20或邮箱为null）的⽤户信息修改
//UPDATE t_user SET age=?, email=? WHERE (username LIKE ? AND (age > ? ORemail IS NULL))
//lambda表达式内的逻辑优先运算
        queryWrapper
                .like("user_name", "ggg")
                .and(i -> i.gt("age", 20)
                .or()
                .isNull("email"));
        TblUser user = new TblUser();
        user.setAge(18);
        user.setEmail("user@atguigu.com");
        int result = userMapper.update(user, queryWrapper);
        System.out.println("受影响的⾏数：" + result);
    }

    @Test
    public void test05() {
//查询⽤户信息的username和age字段
//SELECT username,age FROM t_user
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("username", "age");
//selectMaps()返回Map集合列表，通常配合select()使⽤，避免User对象中没有被查询到的列值为null
        List<Map<String, Object>> maps = userMapper.selectMaps(queryWrapper);
        maps.forEach(System.out::println);
    }

    @Test
    public void test06() {
//查询id⼩于等于3的⽤户信息
//SELECT id,username AS name,age,email,is_deleted FROM t_user WHERE (id IN(select id from t_user where id <= 3))
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.geSql("age", "select age from tbl_user where user_name = 'Billie'");
//        queryWrapper.inSql("id", "select id from tbl_user where id <= 3");
        //gt:grather than 大于
        //lt:less than 小于
        //ge:grather equal 大于等于
        //le:less equal 小于等于
        List<TblUser> list = userMapper.selectList(queryWrapper);
        list.forEach(System.out::println);
    }

    @Test
    public void test07() {
//将（年龄⼤于20或邮箱为null）并且⽤户名中包含有a的⽤户信息修改
//组装set⼦句以及修改条件
        UpdateWrapper<TblUser> updateWrapper = new UpdateWrapper<>();
//lambda表达式内的逻辑优先运算
        updateWrapper.set("age", 35)
                .set("email", "user@163.com")
                .like("user_name", "ybc")
                .and(i -> i.gt("age", 20).or().isNull("email"));
//这⾥必须要创建User对象，否则⽆法应⽤⾃动填充。如果没有⾃动填充，可以设置为null
//UPDATE t_user SET username=?, age=?,email=? WHERE (username LIKE ? AND(age > ? OR email IS NULL))
        TblUser user = new TblUser();
        user.setName("李四");
        int result = userMapper.update(user, updateWrapper);
//UPDATE t_user SET age=?,email=? WHERE (username LIKE ? AND (age > ? OR email IS NULL))
        //int result = userMapper.update(null, updateWrapper);
        System.out.println(result);
    }


    @Test
    public void test08() {
//定义查询条件，有可能为null（⽤户未输⼊或未选择）
        String username = "ggg";
        Integer ageBegin = 10;
        Integer ageEnd = 24;
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
//StringUtils.isNotBlank()判断某字符串是否不为空且⻓度不为0且不由空⽩符(whitespace)构成
        if(StringUtils.isNotBlank(username))
        { queryWrapper.like("user_name", username);
        }
        if(ageBegin != null){ queryWrapper.ge("age", ageBegin);
        }
        if(ageEnd != null){ queryWrapper.le("age", ageEnd);
        }
//SELECT id,username AS name,age,email,is_deleted FROM t_user WHERE (age >=? AND age <= ?)
        List<TblUser> users = userMapper.selectList(queryWrapper);
        users.forEach(System.out::println);
    }

    @Test
    public void test08UseCondition() {
//定义查询条件，有可能为null（⽤户未输⼊或未选择）
        String username = null;
        Integer ageBegin = 10; Integer ageEnd = 30;
        QueryWrapper<TblUser> queryWrapper = new QueryWrapper<>();
//StringUtils.isNotBlank()判断某字符串是否不为空且⻓度不为0且不由空⽩符(whitespace)构成
        queryWrapper
                .like(StringUtils.isNotBlank(username), "user_name", "ggg")
                .ge(ageBegin != null, "age", ageBegin)
                .le(ageEnd != null, "age", ageEnd);
//SELECT id,username AS name,age,email,is_deleted FROM t_user WHERE (age >=? AND age <= ?)
        List<TblUser> users = userMapper.selectList(queryWrapper);
        users.forEach(System.out::println);
    }

    @Test
    public void test09() {
//定义查询条件，有可能为null（⽤户未输⼊）
        String username = "ggg";
        Integer ageBegin = 10;
        Integer ageEnd = 24;
        LambdaQueryWrapper<TblUser> queryWrapper = new LambdaQueryWrapper<>();
//    避免使⽤字符串表示字段，防⽌运⾏时错误
        queryWrapper
                .like(StringUtils.isNotBlank(username), TblUser::getName, username)
                .ge(ageBegin != null, TblUser::getAge, ageBegin)
                .le(ageEnd != null, TblUser::getAge, ageEnd);
        List<TblUser> users = userMapper.selectList(queryWrapper);
        users.forEach(System.out::println);
    }

    @Test
    public void test10() {
        //组装set⼦句
        LambdaUpdateWrapper<TblUser> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper
                .set(TblUser::getAge, 18)
                .set(TblUser::getEmail, "user@atguigu.com")
                .like(TblUser::getName, "ggg")
                .and(i -> i.lt(TblUser::getAge, 24).or().isNull(TblUser::getEmail));
        //lambda表达式内的逻辑优先运算
        TblUser user = new TblUser();
        int result = userMapper.update(user, updateWrapper);
        System.out.println("受影响的⾏数：" + result);
    }
}

