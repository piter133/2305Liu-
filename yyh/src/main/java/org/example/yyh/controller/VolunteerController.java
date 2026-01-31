package org.example.yyh.controller;


import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.excel.util.StringUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.common.Result;
import org.example.yyh.domain.Volunteer;
import org.example.yyh.service.VolunteerService;
import org.example.yyh.query.VolunteerQuery;
import org.example.yyh.vo.VolunteerVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/volunteer")
public class VolunteerController {

    @Autowired
    private VolunteerService volunteerService;

    @GetMapping("/getVolunteerList")
    public Result<Page<VolunteerVO>>getVolunteerList(
            VolunteerQuery volunteerQuery){
//        Page<Volunteer> page = new Page<>(volunteerQuery.getPage(), volunteerQuery.getLimit());
//        QueryWrapper<Volunteer> queryWrapper = new QueryWrapper<>();
//        queryWrapper.like(StringUtils.isNotBlank(volunteerQuery.getName()),"name", volunteerQuery.getName())
//                .like(StringUtils.isNotBlank(volunteerQuery.getMobile()),"mobile", volunteerQuery.getMobile())
//                .eq(volunteerQuery.getAuditStatus() != null,"audit_status", volunteerQuery.getAuditStatus());
//        volunteerService.page(page,queryWrapper);

        //1.直接调用我们自己定义的方法
        Page<VolunteerVO> page = volunteerService.getVolunteerPage(volunteerQuery);
        return Result.ok(page,"查询志愿者分页数据成功");
    }


    //添加志愿者
    @PostMapping("/addVolunteer")
    public Result<String> addVolunteer(
            @RequestBody VolunteerVO volunteerVO){

        //设置默认值
        volunteerVO.setStar("0");//服务的星级
        volunteerVO.setComplaints("0");//投诉的数量
        volunteerVO.setCumulativeDuration("0");//服务累计时长
        volunteerVO.setCumulativeSingular("0");//服务累计单数
        volunteerVO.setAuditStatus(0);//审核状态
        volunteerVO.setSource(2);// 来源
        volunteerVO.setCreateTime(new Date());
        volunteerVO.setUpdateTime(new Date());
        boolean save = volunteerService.addVolunteer(volunteerVO);
        if (save){
            return Result.ok("添加志愿者成功");
        }
        return Result.error("添加志愿者失败");
    }

    //根据ID获取志愿者详情
    @GetMapping("/getVolunteerDetails")
    public Result<VolunteerVO> getVolunteerDetails(
            @RequestParam("volunteerId") Long id){
        VolunteerVO volunteerVO = volunteerService.getVolunteerDetailsById(id);
        return Result.ok(volunteerVO,"查询志愿者详情成功");
    }

    @PostMapping("/editVolunteer")
    public Result<String> editVolunteer(
            @RequestBody VolunteerVO volunteerVO){
        boolean update = volunteerService.editVolunteer(volunteerVO);
        if (update){
            return Result.ok("修改志愿者信息成功");
        }
        return Result.error("修改志愿者信息失败");
    }
    //审核通过
    @PostMapping("/passVolunteer")
    public Result<String> passVolunteer
            (@RequestBody List<String> ids){
        //1.判断参数
        if(CollectionUtil.isNotEmpty(ids)){
            List<Volunteer> volunteers = new ArrayList<>();
            for (String id : ids) {
                Volunteer volunteer = new Volunteer();
                volunteer.setId(Long.parseLong(id));//设置ID
                volunteer.setAuditStatus(1);//审核状态
                volunteers.add(volunteer);
            }
            //批量修改
            boolean result = volunteerService.updateBatchById(volunteers);
            if (result){
                return Result.error("审核失败");
            }
        }
        return Result.ok("审核通过成功");
    }

    @PostMapping("/notPassVolunteer")
    public Result<String> notPassVolunteer
            (@RequestBody List<String> ids){
        //1.判断参数
        if(CollectionUtil.isNotEmpty(ids)){
            List<Volunteer> volunteers = new ArrayList<>();
            for (String id : ids) {
                Volunteer volunteer = new Volunteer();
                volunteer.setId(Long.parseLong(id));//设置ID
                volunteer.setAuditStatus(2);//审核状态
                volunteers.add(volunteer);
            }
            //批量修改
            boolean result = volunteerService.updateBatchById(volunteers);
            if (result){
                return Result.error("审核不通过失败");
            }
        }
        return Result.ok("审核不通过成功");
    }

    //拉黑志愿者
    @PostMapping("/blacklistVolunteer")
    public Result<String> blacklistVolunteer
            (String volunteerId){
        //1.判断参数
        Volunteer volunteer = new Volunteer();
        volunteer.setId(Long.parseLong(volunteerId));
        volunteer.setAuditStatus(3);
        boolean result = volunteerService.updateById(volunteer);
        if (result){
            return Result.ok("拉黑志愿者成功");
        }
        return Result.error("拉黑志愿者失败");
    }
    //恢复志愿者
    @PostMapping("/recoverVolunteer")
    public Result<String> recoverVolunteer
            (String volunteerId){
        //1.判断参数
        Volunteer volunteer = new Volunteer();
        volunteer.setId(Long.parseLong(volunteerId));
        volunteer.setAuditStatus(1);//将审核者的状态设置为审核通过
        boolean result = volunteerService.updateById(volunteer);
        if (result){
            return Result.ok("恢复志愿者成功");
        }
        return Result.error("恢复志愿者失败");
    }

    //根据条件查询志愿者分页列表，然后导出
    @PostMapping("/exportExcel")
    public Result<String> exportExcel(VolunteerQuery volunteerQuery){
        volunteerService.exportExcel(volunteerQuery);
        return Result.ok("导出成功");
    }
}

