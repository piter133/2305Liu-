package org.example.yyh.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.yyh.common.Result;
import org.example.yyh.domain.Advertisement;
import org.example.yyh.domain.Member;
import org.example.yyh.service.AdvertisementService;
import org.example.yyh.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;


@Tag(name ="广告管理", description ="广告管理接口")
@RestController//相当于@Controller+@ResponseBody
@RequestMapping("/advertisement")
public class AdvertisementController {

    @Autowired
    private AdvertisementService advertisementService;

    @GetMapping("/getAdvertisementList")
@Operation(summary = "分页获取广告信息列表", description = "分页获取广告信息列表")
public Result<Page<Advertisement>> getAdvertisementPage(
        @Parameter(description = "当前页码", required = true)@RequestParam("page") Integer pageNo,
        @Parameter(description = "每页记录数", required = true)@RequestParam("limit") Integer pageSize) {
    // 临时去除地区限制进行测试
        Page<Advertisement> page = advertisementService.page(new Page<>(pageNo, pageSize));
    //Page<Member> page = memberService.getPage(pageNo, pageSize, null);
    return Result.ok(page, "广告分页列表获取成功");
}


    /*
    添加会员
     */
    @PostMapping("/addAdvertisement")
    @Operation(summary = "添加广告记录",description = "description添加广告记录")
    public Result<String> addAdvertisement(
            @Parameter(description ="会员对象",required = true)
            @RequestBody Advertisement advertisement) {
        advertisement.setCreateTime(new Date());//创建时间
        advertisement.setUpdateTime(new Date());//修改时间
        boolean result = advertisementService.save(advertisement);
        if (!result) {
            return Result.error("添加广告失败");
        }
        return Result.ok("添加广告成功");
    }

    /*
    根据id查询会员
     */
    @GetMapping("/getAdvertisementDetails")
    @Operation(summary = "根据id查询广告记录",description = "description根据id查询广告记录")
    public Result<Advertisement> getAdvertisementDetails(@Parameter(description ="广告记录id",required = true) Long id) {
        Advertisement advertisement = advertisementService.getById(id);
        return Result.ok(advertisement,"根据广告ID查询成功");
    }

    /*
    修改会员（提供id）
     */
    @PutMapping("/updateAdvertisement")
    @Operation(summary = "修改广告记录",description = "description修改广告记录")
    public Result<String> updateAdvertisement(@Parameter(description ="会员对象",required = true) @RequestBody Advertisement advertisement) {
        boolean result = advertisementService.saveOrUpdate(advertisement);
        if (!result){
            return Result.error("修改广告失败");
        }
        return Result.ok("修改广告成功");
    }

    /*
    删除会员
     */
    @DeleteMapping("/deleteAdvertisement")
    @Operation(summary = "删除广告记录",description = "description删除广告记录")
    public Result<String> deleteAdvertisement(@Parameter(description ="会员id",required = true) Long id) {
        boolean result = advertisementService.removeById(id);
        if (!result){
            return Result.error("删除广告失败");
        }
        return Result.ok("删除广告成功");
    }


    //启用广告记录
    @PostMapping("/enableAdvertisement")
    public Result<String> enableAdvertisement(@Parameter(description ="广告记录id",required = true) Long advertisementId) {
        Advertisement advertisement = advertisementService.getById(advertisementId);
        advertisement.setStatus(1);
        boolean result = advertisementService.updateById(advertisement);
        if (!result){
            return Result.error("启用广告失败");
        }
        return Result.ok("启用广告成功");
    }

    @PostMapping("/discontinuedAdvertisement")
    public Result<String> discontinuedAdvertisement(@Parameter(description ="广告记录id",required = true) Long advertisementId) {
        Advertisement advertisement = advertisementService.getById(advertisementId);
        advertisement.setStatus(0);
        boolean result = advertisementService.updateById(advertisement);
        if (!result){
            return Result.error("停启用广告失败");
        }
        return Result.ok("停启用广告成功");
    }
}
