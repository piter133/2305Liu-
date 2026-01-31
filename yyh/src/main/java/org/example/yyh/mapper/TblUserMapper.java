package org.example.yyh.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.example.yyh.domain.TblUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;


public interface TblUserMapper extends BaseMapper<TblUser> {

    /**
     * 根据年龄查询⽤户列表，分⻚显示
     * @param page 分⻚对象,xml中可以从⾥⾯进⾏取值,传递参数 Page 即⾃动分⻚,必须放在第⼀
    位
     * @return
     */
    Page<TblUser> selectPageVo(@Param("page") Page<TblUser> page, @Param("age") Integer age);
}




