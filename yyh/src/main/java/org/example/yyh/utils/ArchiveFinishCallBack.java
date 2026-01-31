package org.example.yyh.utils;

import org.example.yyh.domain.Archive;
import org.example.yyh.service.ArchiveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ArchiveFinishCallBack implements ExcelFinishCallBack<Archive>{

    @Autowired
    ArchiveService archiveService;

    @Override
    public void doAfterAllAnalysed(List<Archive> result) {
        //批量保存
        archiveService.saveBatch(result);
    }

    @Override
    public void doSaveBatch(List<Archive> result) {
        ExcelFinishCallBack.super.doSaveBatch(result);
    }
}
