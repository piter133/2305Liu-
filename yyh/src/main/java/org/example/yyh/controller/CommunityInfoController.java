package org.example.yyh.controller;


import org.example.yyh.common.Result;
import org.example.yyh.domain.CommunityInfo;
import org.example.yyh.service.CommunityInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/community-info")
public class CommunityInfoController {

    @Autowired
    private CommunityInfoService communityInfoService;


    //获取辖区范围
    @GetMapping("/getJurisdictionScope")
    public Result<CommunityInfo> getJurisdictionScope(Long communityId){
        CommunityInfo communityInfo = communityInfoService.getById(communityId);
        if (communityInfo == null){
            return  Result.error("获取辖区范围失败");
        }
        return Result.ok(communityInfo,"获取辖区范围成功");
    }

    @PostMapping("/setJurisdictionScope")
    public Result<String> setJurisdictionScope(@RequestBody CommunityInfo communityInfo){
        boolean result = communityInfoService.updateById(communityInfo);
        if (!result){
            return Result.error("设置辖区范围失败");
        }
        return Result.ok("设置辖区范围成功");
    }

}
