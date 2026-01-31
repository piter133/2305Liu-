package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.Member;
import org.example.yyh.service.MemberService;
import org.example.yyh.mapper.MemberMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 龙炜波
* @description 针对表【t_member】的数据库操作Service实现
* @createDate 2025-08-22 15:34:09
*/
@Service
public class MemberServiceImpl extends ServiceImpl<MemberMapper, Member>
    implements MemberService{

    @Autowired
    private MemberMapper memberMapper;

    @Override
    public Page<Member> getPage(Integer pageNo, Integer pageSize, String address) {
        //1.创造page对象
        Page<Member> page = new Page<>(pageNo, pageSize);
        memberMapper.selectPageVo(page, address);
        return page;
    }

    @Override
    public List<Member> getMemberList() {
        return memberMapper.selectAll();
    }
}




