package org.example.yyh.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.*;
import org.example.yyh.mapper.UserMapper;
import org.example.yyh.query.VolunteerQuery;
import org.example.yyh.service.*;
import org.example.yyh.mapper.VolunteerMapper;
import org.example.yyh.utils.ExcelUtils;
import org.example.yyh.vo.VolunteerExcelVO;
import org.example.yyh.vo.VolunteerVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
* @author 无一
* @description 针对表【volunteer(志愿者表)】的数据库操作Service实现
* @createDate 2025-09-11 14:49:12
*/
@Service
public class VolunteerServiceImpl extends ServiceImpl<VolunteerMapper, Volunteer>
    implements VolunteerService {


    @Autowired
    private VolunteerMapper volunteerMapper;
    @Autowired
    private UserService userService;
    @Autowired
    private ServiceContentService serviceContentService;
    @Autowired
    private VolunteerImagesService volunteerImagesService;
    @Autowired
    private VolunteerServiceContentService volunteerServiceContentService;

    @Override
    public Page<VolunteerVO> getVolunteerPage(VolunteerQuery volunteerQuery) {
        //1.创建Page对象
        Page<VolunteerVO> page = new Page<>(volunteerQuery.getPage(), volunteerQuery.getLimit());
        volunteerMapper.selectVolunteerPageWithAllDetails(page, volunteerQuery);
        return page;
    }

    @Override
    public boolean addVolunteer(VolunteerVO volunteerVO) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("mobile", volunteerVO.getMobile());
        User newUser = userService.getOne(queryWrapper);

        //定义一个变量
        long userId = 0L;
        boolean flag = false;//表示志愿者表中是否存在
        if (newUser != null) {
            // 用户已存在，直接获取ID
            userId = newUser.getId();

            // 检查该用户是否已经是志愿者
            QueryWrapper<Volunteer> queryWrapper2 = new QueryWrapper<>();
            queryWrapper2.eq("user_id", userId);
            Volunteer existingVolunteer = volunteerMapper.selectOne(queryWrapper2);
            if (existingVolunteer != null) {
                flag = true;
            }
        } else {
            // 用户不存在，创建新用户
            newUser = new User();
            newUser.setUsername(volunteerVO.getMobile());
            newUser.setPassword("123456");
            newUser.setName(volunteerVO.getMobile());
            newUser.setMobile(volunteerVO.getMobile());
            newUser.setRoles(2);//表示普通管理员
            newUser.setStatus(1);//启用
            newUser.setCommunityName(volunteerVO.getCommunityName());
            newUser.setFontBigFlag(0);//字体大小
            userService.save(newUser);
            userId = newUser.getId();//新增之后
        }
        if (!flag) {
            //2.同步志愿者服务内容表
            if (CollectionUtils.isNotEmpty(volunteerVO.getServiceContentId())) {
                for (String serviceContentId : volunteerVO.getServiceContentId()) {
                    VolunteerServiceContent newVolunteerServiceContent = new VolunteerServiceContent();
                    newVolunteerServiceContent.setServiceContentId(Long.parseLong(serviceContentId));
                    newVolunteerServiceContent.setVolunteerUserId(userId);//设置用户ID
                    ServiceContent serviceContent = serviceContentService.getById(serviceContentId);
                    newVolunteerServiceContent.setServiceTypeId(serviceContent.getServiceTypeId());//设置服务类型的ID
                    newVolunteerServiceContent.setCreateTime(new Date());
                    newVolunteerServiceContent.setUpdateTime(new Date());
                    volunteerServiceContentService.save(newVolunteerServiceContent);//新增记录

                }
            }
            //添加志愿者表记录
            Volunteer newVolunteer = new Volunteer();
            newVolunteer.setUserId(userId);
            newVolunteer.setName(volunteerVO.getName());
            newVolunteer.setSex(volunteerVO.getSex());
            newVolunteer.setNation(volunteerVO.getNation());
            newVolunteer.setAge(volunteerVO.getAge());
            newVolunteer.setIdCard(volunteerVO.getIdCard());
            newVolunteer.setMobile(volunteerVO.getMobile());
            newVolunteer.setAddress(volunteerVO.getAddress());
            newVolunteer.setServiceStartHour(volunteerVO.getServiceStartHour());
            newVolunteer.setServiceEndHour(volunteerVO.getServiceEndHour());
            newVolunteer.setStar(volunteerVO.getStar());
            newVolunteer.setCumulativeDuration(volunteerVO.getCumulativeDuration());
            newVolunteer.setCumulativeSingular(Integer.parseInt(volunteerVO.getCumulativeSingular()));
            newVolunteer.setCertificateFlag(volunteerVO.getCertificateFlag());
            newVolunteer.setWeekendsTakeOrders(volunteerVO.getWeekendsTakeOrders());
            newVolunteer.setIdCardFrontImage(volunteerVO.getIdCardFrontImage());
            newVolunteer.setIdCardBackImage(volunteerVO.getIdCardBackImage());
            newVolunteer.setIdCardHolderImage(volunteerVO.getIdCardHolderImage());
            newVolunteer.setAuditStatus(volunteerVO.getAuditStatus());
            newVolunteer.setSource(volunteerVO.getSource());
//            newVolunteer.setCreateUserId(userId);
            newVolunteer.setCreateTime(new Date());
            newVolunteer.setUpdateTime(new Date());
            volunteerMapper.insert(newVolunteer);//新增完毕以后才会有志愿者的ID
            //设置一下新增用户的ID

            //同步更新志愿者证书图片表

            if (CollectionUtils.isNotEmpty(volunteerVO.getCertificateImage())) {
                List<VolunteerImages> imagesList = new ArrayList<>();
                for (String certificateImage : volunteerVO.getCertificateImage()) {
                    VolunteerImages newVolunteerImages = new VolunteerImages();
                    newVolunteerImages.setVolunteerId(newVolunteer.getId());
                    newVolunteerImages.setCertificateImage(certificateImage);
                    newVolunteerImages.setCreateTime(new Date());
                    newVolunteerImages.setUpdateTime(new Date());
                    imagesList.add(newVolunteerImages);
                }
                volunteerImagesService.saveBatch(imagesList);
            }
            return true;
        }else{
            throw new RuntimeException("该用户已申请成为志愿者");
        }
    }

    @Override
    public VolunteerVO getVolunteerDetailsById(Long id) {
        return volunteerMapper.getVolunteerDetailsById(id);
    }

    @Override
    public boolean editVolunteer(VolunteerVO volunteerVO) {
        //1.根据用户ID清空志愿者服务内容表的记录
        //1.1获取用户ID
        String userId = volunteerVO.getUserId();
        //1.2构建删除条件
        QueryWrapper<VolunteerServiceContent> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("volunteer_user_id", userId);
        volunteerServiceContentService.remove(queryWrapper);//根据条件删除记录
        //2.重新保存记录到服务内容表
            if (CollectionUtils.isNotEmpty(volunteerVO.getServiceContentId())) {
                for (String serviceContentId : volunteerVO.getServiceContentId()) {
                    VolunteerServiceContent newVolunteerServiceContent = new VolunteerServiceContent();
                    newVolunteerServiceContent.setServiceContentId(Long.parseLong(serviceContentId));
                    newVolunteerServiceContent.setVolunteerUserId(Long.parseLong(volunteerVO.getUserId()));//设置用户ID
                    ServiceContent serviceContent = serviceContentService.getById(serviceContentId);
                    newVolunteerServiceContent.setServiceTypeId(serviceContent.getServiceTypeId());//设置服务类型的ID
                    newVolunteerServiceContent.setCreateTime(new Date());
                    newVolunteerServiceContent.setUpdateTime(new Date());
                    volunteerServiceContentService.save(newVolunteerServiceContent);//新增记录

                }
            }
        //3.将volunteerVO的属性值复制给newVolunteer
        //添加志愿者表记录
        Volunteer newVolunteer = new Volunteer();
            newVolunteer.setId(Long.parseLong(volunteerVO.getId()));
        newVolunteer.setUserId(Long.parseLong(volunteerVO.getUserId()));
        newVolunteer.setName(volunteerVO.getName());
        newVolunteer.setSex(volunteerVO.getSex());
        newVolunteer.setNation(volunteerVO.getNation());
        newVolunteer.setAge(volunteerVO.getAge());
        newVolunteer.setIdCard(volunteerVO.getIdCard());
        newVolunteer.setMobile(volunteerVO.getMobile());
        newVolunteer.setAddress(volunteerVO.getAddress());
        newVolunteer.setServiceStartHour(volunteerVO.getServiceStartHour());
        newVolunteer.setServiceEndHour(volunteerVO.getServiceEndHour());
//        newVolunteer.setStar(volunteerVO.getStar());
//        newVolunteer.setCumulativeDuration(volunteerVO.getCumulativeDuration());
//        newVolunteer.setCumulativeSingular(Integer.parseInt(volunteerVO.getCumulativeSingular()));
        newVolunteer.setCertificateFlag(volunteerVO.getCertificateFlag());
        newVolunteer.setWeekendsTakeOrders(volunteerVO.getWeekendsTakeOrders());
        newVolunteer.setIdCardFrontImage(volunteerVO.getIdCardFrontImage());
        newVolunteer.setIdCardBackImage(volunteerVO.getIdCardBackImage());
        newVolunteer.setIdCardHolderImage(volunteerVO.getIdCardHolderImage());
//        newVolunteer.setAuditStatus(volunteerVO.getAuditStatus());
//        newVolunteer.setSource(volunteerVO.getSource());
//            newVolunteer.setCreateUserId(userId);
//        newVolunteer.setCreateTime(new Date());
        newVolunteer.setUpdateTime(new Date());
        //4.根据志愿者ID清空技能证书表的记录
            QueryWrapper<VolunteerImages> queryWrapper2 = new QueryWrapper<>();
            queryWrapper2.eq("volunteer_id", volunteerVO.getId());
            volunteerImagesService.remove(queryWrapper2);
        //5.重新保存技能证书表
        //同步更新志愿者证书图片表

        if (CollectionUtils.isNotEmpty(volunteerVO.getCertificateImage())) {
            List<VolunteerImages> imagesList = new ArrayList<>();
            for (String certificateImage : volunteerVO.getCertificateImage()) {
                VolunteerImages newVolunteerImages = new VolunteerImages();
                newVolunteerImages.setVolunteerId(Long.parseLong(volunteerVO.getId()));
                newVolunteerImages.setCertificateImage(certificateImage);
                newVolunteerImages.setCreateTime(new Date());
                newVolunteerImages.setUpdateTime(new Date());
                imagesList.add(newVolunteerImages);
            }
            volunteerImagesService.saveBatch(imagesList);
        }
        //6.更新志愿者记录表
        boolean result = this.updateById(newVolunteer);
        return result;
    }

    @Override
    public void exportExcel(VolunteerQuery volunteerQuery) {
        //1.根据条件创建Page对象
        Page<VolunteerVO> page = new Page<>(volunteerQuery.getPage(), volunteerQuery.getLimit());
        //2.创建查询条件
        volunteerMapper.selectVolunteerPageWithAllDetails(page, volunteerQuery);
        //3.获取分页的数据集合
        List<VolunteerVO> volunteerVOList = page.getRecords();
        List<VolunteerExcelVO> volunteerExcelVOList = new ArrayList<>();
        for (int row = 0; row <volunteerVOList.size() ; row++) {
            VolunteerExcelVO volunteerExcelVO = new VolunteerExcelVO();
            volunteerExcelVO.setRowIndex(row+1);//设置序号
            volunteerExcelVO.setName(volunteerVOList.get(row).getName());
            volunteerExcelVO.setMobile(volunteerVOList.get(row).getMobile());
            volunteerExcelVO.setAge(volunteerVOList.get(row).getAge());
            volunteerExcelVO.setStar(volunteerVOList.get(row).getStar());
            volunteerExcelVO.setCumulativeDuration(volunteerVOList.get(row).getCumulativeDuration());
            volunteerExcelVO.setCumulativeSingular(volunteerVOList.get(row).getCumulativeSingular());
            volunteerExcelVO.setCertificateFlag(volunteerVOList.get(row).getCertificateFlag());
            if(CollectionUtil.isNotEmpty(volunteerVOList.get(row).getServiceType())){
                volunteerExcelVO.setServiceType(volunteerVOList.get(row).getServiceType().stream()
                        .collect(Collectors.joining("、")));
            }

            if (CollectionUtil.isNotEmpty(volunteerVOList.get(row).getServiceContent())){
                volunteerExcelVO.setServiceContent(volunteerVOList.get(row).getServiceContent().stream()
                        .collect(Collectors.joining("、")));
            }
//            volunteerExcelVO.setServiceType(volunteerVOList.get(row).getServiceType());
//            volunteerExcelVO.setServiceContent(volunteerVOList.get(row).getServiceContent());
            volunteerExcelVO.setAuditStatus(volunteerVOList.get(row).getAuditStatus());
            volunteerExcelVO.setSex(volunteerVOList.get(row).getSex());
            volunteerExcelVO.setNation(volunteerVOList.get(row).getNation());
            volunteerExcelVO.setIdCard(volunteerVOList.get(row).getIdCard());
            volunteerExcelVO.setAddress(volunteerVOList.get(row).getAddress());
            volunteerExcelVO.setWeekendsTakeOrders(volunteerVOList.get(row).getWeekendsTakeOrders());
            volunteerExcelVOList.add(volunteerExcelVO);

        }
        //ExcelWriter writer = EasyExcel.write(new FileOutputStream("D:/volunteer.xlsx"), VolunteerVO.class).build();
        ExcelUtils.excelExport(VolunteerExcelVO.class, "志愿者列表.xlsx","sheet1",volunteerExcelVOList);

    }
}





