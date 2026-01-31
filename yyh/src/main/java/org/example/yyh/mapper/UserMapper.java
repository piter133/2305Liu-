package org.example.yyh.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.example.yyh.domain.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 无一
* @description 针对表【user(用户表)】的数据库操作Mapper
* @createDate 2025-08-29 11:51:33
* @Entity org.example.yyh.domain.User
*/
public interface UserMapper extends BaseMapper<User> {

    //查询分页用户列表
    Page<User> getUserPage(Page<User> page, @Param("mobile") String mobile);
}




