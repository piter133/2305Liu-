package org.example.yyh.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.common.Result;
import org.example.yyh.domain.ServiceContent;
import org.example.yyh.domain.ServiceInfo;
import org.example.yyh.service.ServiceContentService;
import org.example.yyh.service.ServiceInfoService;
import org.example.yyh.service.impl.ServiceContentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/service-info")
public class ServiceInfoController {

    @Autowired
    private ServiceInfoService serviceInfoService;

    @Autowired
    private ServiceContentService serviceContentService;


    @PostMapping("/getServiceContent")
    public Result<List<ServiceContent>> getServiceContent(
            @RequestBody List<Long> serviceTypeIds) {
        //1.构造查询条件
        QueryWrapper<ServiceContent> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("service_type_id", serviceTypeIds);
        List<ServiceContent> serviceContentList = serviceContentService.list(queryWrapper);
        return Result.ok(serviceContentList, "根据服务类型的ID服务内容获取成功");
    }

    //分页获取服务记录列表
    @GetMapping("/getServiceInfoList")
    public Result<Page<ServiceInfo>> getServiceInfoList(
            @RequestParam("page") Integer pageNo,
            @RequestParam("limit") Integer pageSize) {
        //1.创建Page对象
        Page<ServiceInfo> page = new Page<>(pageNo, pageSize);
//        serviceInfoService.page(page);
        serviceInfoService.getServiceInfoPage(page);
        return Result.ok(page, "服务记录获取成功");
    }


    //添加服务记录
    @PostMapping("/addServiceInfo")
    public Result<String> addServiceInfo(
            @RequestBody ServiceInfo serviceInfo) {
        boolean save = serviceInfoService.addServiceInfo(serviceInfo);
        if (save) {
            return Result.ok("添加服务记录成功");
        } else {
            return Result.error("添加服务记录失败");
        }
    }

    //根据服务ID查询服务记录
    @GetMapping("/getServiceInfoDetails")
    public Result<ServiceInfo> getServiceInfoDetails(
            @RequestParam("serviceInfoId") Long serviceInfoId) {
        ServiceInfo serviceInfo = serviceInfoService.getServiceInfoById(serviceInfoId);
        if (serviceInfo != null) {
            return Result.ok(serviceInfo, "服务记录获取成功");
        }
        return Result.error("服务记录获取失败");

    }

    //修改服务记录
    @PutMapping("/editServiceInfo")
    public Result<String> editServiceInfo(
            @RequestBody ServiceInfo serviceInfo) {
        boolean update = serviceInfoService.updateServiceInfo(serviceInfo);
        if (update) {
            return Result.ok("修改服务记录成功");
        }
        return Result.error("修改服务记录失败");
    }

    @DeleteMapping("/deleteServiceInfo")
    public Result<String> deleteServiceInfo(
            @RequestParam("serviceInfoId") Long serviceInfoId) {
        boolean delete = serviceInfoService.removeById(serviceInfoId);
        if (delete) {
            return Result.ok("删除服务记录成功");
        }
        return Result.error("删除服务记录失败");
    }
    //下架
    @PostMapping("/offServiceInfo")
    public Result<String> offServiceInfo(
            @RequestBody List<String> ids) {
        boolean result = serviceInfoService.batchOff(ids);
        if (result) {
            return Result.ok("下架服务记录成功");
        }
        return Result.error("下架服务记录失败");
    }
    //上架
    @PostMapping("/shelvesServiceInfo")
    public Result<String> shelvesServiceInfo(
            @RequestBody List<String> ids) {
        boolean result = serviceInfoService.batchOn(ids);
        if (result) {
            return Result.ok("上架服务记录成功");
        }
        return Result.error("上架服务记录失败");
    }
}
