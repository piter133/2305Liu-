package org.example.yyh.service;

import org.example.yyh.domain.Archive;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.yyh.query.ArchiveQuery;

/**
* @author 无一
* @description 针对表【archive(档案表)】的数据库操作Service
* @createDate 2025-09-23 12:43:20
*/
public interface ArchiveService extends IService<Archive> {

    //导出Excel
    void exportExcel(ArchiveQuery query);
}
