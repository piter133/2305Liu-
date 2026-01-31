package org.example.yyh.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.example.yyh.common.Result;
import org.example.yyh.domain.Archive;
import org.example.yyh.domain.Neighborhood;
import org.example.yyh.query.ArchiveQuery;
import org.example.yyh.service.ArchiveService;
import org.example.yyh.utils.ArchiveFinishCallBack;
import org.example.yyh.utils.ExcelUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;

@RestController
@RequestMapping("/archive")
public class ArchiveController {

    @Autowired
    private ArchiveService archiveService;

    @Autowired
    private ArchiveFinishCallBack callback;

    //获取分页档案信息列表
    @GetMapping("/getArchiveList")
    public Result<Page<Archive> > getArchiveList(ArchiveQuery query) {
        //1.创建分页对象
        Page<Archive> page = new Page<>(query.getPage(), query.getLimit());
        //2.创建查询条件
        QueryWrapper<Archive> queryWrapper = new QueryWrapper<>();
        queryWrapper.like(StringUtils.isNotBlank(query.getName()),"name", query.getName())
                .like(StringUtils.isNotBlank(query.getMobile()),"mobile", query.getMobile())
                .eq(query.getAllergicDrugs() != null,"allergic_drugs", query.getAllergicDrugs());

        //3.分页查询
        archiveService.page(page, queryWrapper);
        return Result.ok(page,"获取分页档案信息成功");
    }

    //添加档案信息
    @PostMapping("/addArchive")
    public Result<String> addArchive(@RequestBody Archive archive) {
        archive.setCreateTime(new Date());
        archive.setUpdateTime(new Date());

        boolean result = archiveService.save(archive);
        if (result) {
            return Result.ok("添加档案信息成功");
        }
        return Result.error("添加档案信息失败");
    }

    @GetMapping("/getArchive")
    public Result<Archive> getArchive(@RequestParam("aid") Long id) {
        Archive archive = archiveService.getById(id);
        return Result.ok(archive,"获取档案信息成功");
    }

    @PutMapping("/editArchive")
    public Result<String> editArchive(@RequestBody Archive archive) {
        archive.setUpdateTime(new Date());
        boolean result = archiveService.updateById(archive);
        if (result) {
            return Result.ok("修改档案信息成功");
        }
        return Result.error("修改档案信息失败");
    }

    @DeleteMapping("/deleteArchive")
    public Result<String> deleteArchive(@RequestParam("archiveId") Long id) {
        boolean result = archiveService.removeById(id);
        if (result) {
            return Result.ok("删除档案信息成功");
        }
        return Result.error("删除档案信息失败");
    }

    @PostMapping("/downLoadArchiveTemplate")
    @Operation(summary = "导入档案管理Excel模板下载")
    public void downLoadArchiveTemplate(HttpServletResponse response){
        ExcelUtils.downLoadTemplate(response, "档案批量导入模板");
    }

    //导入
    @PostMapping("/importArchiveExcel")
    @Operation(summary = "导入档案管理Excel文件")
    public Result<String> importArchiveTemplate(
            @RequestParam("file") MultipartFile file) {
        ExcelUtils.readAnalysis(file, Archive.class, callback);
        return Result.ok("导入成功");
    }
//导出
    @PostMapping("/exportArchiveExcel")
    @Operation(summary = "导出档案管理Excel文件")
    public Result<String> exportArchiveExcel(ArchiveQuery archiveQuery) {
        //1.调用services方法导出档案管理Excel文档
        archiveService.exportExcel(archiveQuery);
        return Result.ok("导出成功");
    }
}
