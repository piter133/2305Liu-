package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.Archive;
import org.example.yyh.query.ArchiveQuery;
import org.example.yyh.service.ArchiveService;
import org.example.yyh.mapper.ArchiveMapper;
import org.example.yyh.utils.ExcelUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
* @author 无一
* @description 针对表【archive(档案表)】的数据库操作Service实现
* @createDate 2025-09-23 12:43:20
*/
@Service
public class ArchiveServiceImpl extends ServiceImpl<ArchiveMapper, Archive>
    implements ArchiveService{

    //导出Excel
    @Override
    public void exportExcel(ArchiveQuery query) {
        //1.创建分页对象
        Page<Archive> page = new Page<>(query.getPage(), query.getLimit());
        //2.创建查询条件
        QueryWrapper<Archive> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank(query.getName()),"name", query.getName())
                .like(StringUtils.isNotBlank(query.getMobile()),"mobile", query.getMobile())
                .eq(query.getAllergicDrugs() != null,"allergic_drugs", query.getAllergicDrugs());
        //3.查询
        Page<Archive> achivePage = this.page(page,queryWrapper);
        List< Archive> records = achivePage.getRecords();
        //循环遍历
        for (int i = 0; i < records.size(); i++) {
            Archive archive = records.get(i);
            archive.setRowIndex(i+1);//设置行号
        }
        //4.导出
        ExcelUtils.excelExport(Archive.class, "档案信息.xlsx", "档案信息", records);

    }
}




