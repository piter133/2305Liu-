package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.User;
import org.example.yyh.service.UserService;
import org.example.yyh.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author 无一
* @description 针对表【user(用户表)】的数据库操作Service实现
* @createDate 2025-08-29 11:51:33
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

    @Autowired
    private UserMapper userMapper;

    @Override
    public User adminLogin(String username, String password) {
        //根据条件查询用户
        QueryWrapper<User> QueryWrapper = new QueryWrapper<>();
        QueryWrapper
                .eq("username",username)
                .eq("password",password);
        //2.直接调用通用Service里面的方法获取用户
//        User user = this.getOne(QueryWrapper);
//        3.调用mapper 获取用户
        User user = userMapper.selectOne(QueryWrapper);
        return user;
    }

    @Override
    public Page<User> getUserPage(Integer pageNo, Integer pageSize, String mobile) {
       //1.创建page对象
       Page<User> page = new Page<>(pageNo, pageSize);
       //2.调用Mapper层自己定义的分页方法
        Page<User> userPage = userMapper.getUserPage(page, mobile);
        return userPage;
    }
}




