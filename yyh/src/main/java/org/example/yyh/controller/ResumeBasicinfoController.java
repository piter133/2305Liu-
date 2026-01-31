package org.example.yyh.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.yyh.common.Result;
import org.example.yyh.domain.ResumeBasicinfo;
import org.example.yyh.service.ResumeBasicinfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "简历管理", description ="简历接口")
@RestController
public class ResumeBasicinfoController {
    @Autowired
    private ResumeBasicinfoService resumeBasicinfoService;

    @GetMapping("/getResumePage")
    @Operation(summary = "分页获取简历信息列表", description = "分页获取简历信息列表")
    public Result<Page<ResumeBasicinfo>> getResumeBasicinfoPage(
            @Parameter(description = "当前页码", required = true) Integer pageNo,
            @Parameter(description = "每页记录数", required = true) Integer pageSize) {
        // 临时去除地区限制进行测试
        Page<ResumeBasicinfo> page = resumeBasicinfoService.page(new Page<>(pageNo, pageSize));
        return Result.ok( page,"商品分页列表获取成功");
    }
    //添加简历信息
    @PostMapping("/addReResume")
    @Operation(summary = "添加简历记录",description = "description添加简历信息记录")
    public Result<String> addResumeBasicinfo(@Parameter(description ="简历对象",required = true) ResumeBasicinfo resumeBasicinfo) {
        boolean save = resumeBasicinfoService.save(resumeBasicinfo);
        if (save) {
            return Result.ok("添加成功");
        }
        return Result.error("添加失败");
    }
    //获取简历信息
    @GetMapping("/getResumeById")
    @Operation(summary = "根据id查询简历信息",description = "description根据id查询简历信息")
    public Result<ResumeBasicinfo> getResumeBasicinfoById(@Parameter(description ="简历id",required = true) Long id) {
        ResumeBasicinfo resumeBasicinfo = resumeBasicinfoService.getById(id);
        return Result.ok(resumeBasicinfo,"查询成功");
    }
    //修改简历信息
    @PostMapping("/updateResume")
    @Operation(summary = "修改简历信息",description = "description修改简历信息")
    public Result<String> updateResumeBasicinfo(@Parameter(description ="简历对象",required = true) ResumeBasicinfo resumeBasicinfo) {
        boolean update = resumeBasicinfoService.updateById(resumeBasicinfo);
        if (update) {
            return Result.ok("修改成功");
        }
        return Result.error("修改失败");
    }
    //删除简历信息
    @DeleteMapping("/deleteResume")
    @Operation(summary = "删除简历信息",description = "description删除简历信息")
    public Result<String> deleteResumeBasicinfo(@Parameter(description ="简历id",required = true) Long id) {
        boolean delete = resumeBasicinfoService.removeById(id);
        if (delete) {
            return Result.ok("删除成功");
        }
        return Result.error("删除失败");
    }

}
