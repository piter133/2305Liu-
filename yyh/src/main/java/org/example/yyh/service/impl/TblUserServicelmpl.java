package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.TblUser;
import org.example.yyh.mapper.TblUserMapper;
import org.example.yyh.service.TblUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TblUserServicelmpl extends ServiceImpl<TblUserMapper, TblUser> implements TblUserService {

    @Autowired
    private TblUserMapper tbluserMapper;

    @Override
    public Page<TblUser> getPage(Integer pageNo, Integer pageSize, Integer age) {
        Page<TblUser> page = new Page<>(pageNo, pageSize);
        Page<TblUser> pageObj = tbluserMapper.selectPageVo(page, age);
        return page;
    }
}
