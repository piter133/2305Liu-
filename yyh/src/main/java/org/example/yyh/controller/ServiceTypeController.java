package org.example.yyh.controller;

import org.example.yyh.common.Result;
import org.example.yyh.domain.ServiceType;
import org.example.yyh.service.ServiceTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/service-type")
public class ServiceTypeController {

    @Autowired
    private ServiceTypeService serviceTypeService;

    //获取所有的服务类列表
    @GetMapping("/getServiceTypeList")
    public Result<List<ServiceType>>getServiceTypeList(){
        List<ServiceType> list = serviceTypeService.list();
        return Result.ok(list,"获取所有服务类型列表成功");
    }

}
