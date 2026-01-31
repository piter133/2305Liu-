package org.example.yyh.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 无一
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-08-29 11:51:33
*/
public interface UserService extends IService<User> {

    //管理员登录
    User adminLogin(String username, String password);
    //获取用户分页列表
    Page<User> getUserPage(Integer pageNo, Integer pageSize, String mobile);

}
