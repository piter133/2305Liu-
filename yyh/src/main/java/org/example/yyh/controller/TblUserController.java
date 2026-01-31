package org.example.yyh.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.TblUser;
import org.example.yyh.service.TblUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TblUserController {
    @Autowired
    private TblUserService tblUserService;

    @RequestMapping("getTblUserList")
    public List<TblUser>getTblUserList() {
        List<TblUser> list = tblUserService.list();
        return list;
    }

    @RequestMapping("/getTblUserPage")
    public Page<TblUser> getTblUserPage(Integer pageNo, Integer pageSize) {
//        Page<TblUser> pageObj = new Page<>(pageNo, pageSize);
//        tblUserService.page(pageObj);
//        return pageObj;

        Page<TblUser> page = tblUserService.getPage(pageNo, pageSize, 20);
        return page;
    }
}
