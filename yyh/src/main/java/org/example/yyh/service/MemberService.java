package org.example.yyh.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.Member;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 龙炜波
* @description 针对表【t_member】的数据库操作Service
* @createDate 2025-08-22 15:34:09
*/
public interface MemberService extends IService<Member> {
    /**
     * 根据地址模糊查询会员分页列表
     * @param pageNo
     * @param pageSize
     * @param address
     * @return
     */
    Page<Member> getPage(Integer pageNo, Integer pageSize, String address);

    /**
     * 获取所有的会员记录
     */
    List<Member> getMemberList();
}
