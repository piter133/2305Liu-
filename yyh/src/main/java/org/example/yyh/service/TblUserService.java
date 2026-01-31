package org.example.yyh.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.yyh.domain.TblUser;

public interface TblUserService extends IService<TblUser> {
/**
 * @param pageNo
 * @param pageSize
 * @param age
 * @return
 */
    Page<TblUser> getPage(Integer pageNo, Integer pageSize,Integer age);
}
