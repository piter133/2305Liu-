package org.example.yyh.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
import org.example.yyh.common.Result;
import org.example.yyh.domain.Neighborhood;
import org.example.yyh.mapper.NeighborhoodMapper;
import org.example.yyh.service.NeighborhoodService;
import org.example.yyh.utils.ExcelFinishCallBack;
import org.example.yyh.utils.ExcelUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/neighborhood")
public class NeighborhoodController {


    @Autowired
    private NeighborhoodService neighborhoodService;

    @GetMapping("/getNeighborhoodList")
    public Result<Page<Neighborhood>> getUserPage(
            @RequestParam("page") Integer pageNo,
            @RequestParam("limit") Integer pageSize){
                //1.创建Page对象
        Page<Neighborhood> page = new Page<>(pageNo, pageSize);
        //2.分页查询
        neighborhoodService.page(page);
        return Result.ok(page, "获取小区列表分页数据成功");
    }

    @PostMapping("/addNeighborhood")
    public Result<String> addNeighborhood(
            @RequestBody Neighborhood neighborhood){
        //设置未传递参数的字段
        neighborhood.setCreateTime(new Date());
        neighborhood.setUpdateTime(new Date());
        //获取当前登录用户
        //neighborhood.setCreateUserId(1);
        boolean result = neighborhoodService.save(neighborhood);
        if(!result){
            return Result.error("添加小区失败");
        }
        return Result.ok("添加小区成功");
    }

        @PostMapping("/downLoadNeighborhoodTemplate")
        @Operation(summary = "导入小区Excel模板下载")
        public void downLoadNeighborhoodTemplate(HttpServletResponse response){
        ExcelUtils.downLoadTemplate(response, "小区批量导入模板");
    }

        @PostMapping("/importNeighborhoodExcel")
        @Operation(summary = "导入小区Excel文件")
        public Result<String> importNeighborhoodExcel(
                @RequestParam("file") MultipartFile file) {
            boolean res = false;
            try {
                res = neighborhoodService.importNeighborhoodExcel(ExcelUtils.getDataFromExcelXlsx(file, 2));
            } catch (IOException exception) {
                return Result.error("导入小区失败");
            }
            if (!res) {
                return Result.error("导入小区失败");
            }
                return Result.ok("导入小区成功");
        }

        //修改小区
        @PutMapping("/editNeighborhood")
        public Result<String> editNeighborhood(
                @RequestBody Neighborhood neighborhood){
            //设置未传递参数的字段
            neighborhood.setUpdateTime(new Date());
            boolean result = neighborhoodService.updateById(neighborhood);
            if(!result){
                return Result.error("修改小区失败");
            }
            return Result.ok("修改小区成功");
        }

        //删除小区
        @DeleteMapping("/deleteNeighborhood")
        public Result<String> deleteNeighborhood(@RequestParam("neighborhoodId")Long id){
        boolean result = neighborhoodService.removeById(id);
        if (!result){
            return Result.error("删除失败");
        }
        return Result.ok("删除成功");
        }
}



