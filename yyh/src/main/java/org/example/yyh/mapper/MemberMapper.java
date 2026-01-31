package org.example.yyh.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import org.example.yyh.domain.Member;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
* @author 龙炜波
* @description 针对表【t_member】的数据库操作Mapper
* @createDate 2025-08-22 15:34:09
* @Entity org.example.yyh.domain.Member
*/
public interface MemberMapper extends BaseMapper<Member> {

    /**
     * 根据年龄查询⽤户列表，分⻚显示
     * @param page 分⻚对象,xml中可以从⾥⾯进⾏取值,传递参数 Page 即⾃动分⻚,必须放在第⼀
    位
     * @return
     */

Page<Member> selectPageVo(
        @Param("page") Page<Member> page,
        @Param("address") String address);


/**
 * 查询所有的会员记录
 */
List<Member> selectAll();

}




