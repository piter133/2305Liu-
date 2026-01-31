package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.common.Result;
import org.example.yyh.domain.ServiceContent;
import org.example.yyh.domain.ServiceInfo;
import org.example.yyh.service.ServiceContentService;
import org.example.yyh.service.ServiceInfoService;
import org.example.yyh.mapper.ServiceInfoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
* @author 无一
* @description 针对表【service_info(服务表)】的数据库操作Service实现
* @createDate 2025-09-03 10:46:19
*/
@Service
public class ServiceInfoServiceImpl extends ServiceImpl<ServiceInfoMapper, ServiceInfo>
    implements ServiceInfoService{

    @Autowired
    private ServiceInfoMapper serviceInfoMapper;

    @Autowired
    private ServiceContentService serviceContentService;

    @Override
    public Page<ServiceInfo> getServiceInfoPage(Page<ServiceInfo> page) {
        return serviceInfoMapper.getServiceInfoPage(page);
    }

    @Override
    public boolean addServiceInfo(ServiceInfo serviceInfo) {
        serviceInfo.setCreateTime(new Date());//设置创建时间
        serviceInfo.setUpdateTime(new Date());//设置更新时间
        //1.获取服务内容，然后保存服务内容ID
        String serviceContent = serviceInfo.getServiceContent();
        if (serviceContent != null && !serviceContent.equals("")) {
            ServiceContent newServiceContent = new ServiceContent();
            newServiceContent.setServiceContentName(serviceContent);//设置服务内容名称
            newServiceContent.setServiceTypeId(serviceInfo.getServiceTypeId());
            serviceContentService.save(newServiceContent);

            //2.获取服务内容ID
            Long serviceContentId = newServiceContent.getServiceContentId();
            serviceInfo.setServiceContentId(serviceContentId);//设置服务内容ID
            return save(serviceInfo);
        }
        return false;
    }

    @Override
    public ServiceInfo getServiceInfoById(Long serviceInfoId) {
        return serviceInfoMapper.getServiceInfoById(serviceInfoId);
    }

    @Override
    public boolean updateServiceInfo(ServiceInfo serviceInfo) {
        //1.获取服务内容，然后保存服务内容ID
        String serviceContent = serviceInfo.getServiceContent();
        if (serviceContent != null && !serviceContent.equals("")) {
            //2.获取服务内容ID
          Long serviceContentId = serviceInfo.getServiceContentId();
          //3.创建服务内容对象
            ServiceContent newServiceContent = new ServiceContent();
            newServiceContent.setServiceContentId(serviceContentId);
            newServiceContent.setServiceContentName(serviceContent);
            serviceContentService.updateById(newServiceContent);
            //4.更新服务内容
            return updateById(serviceInfo);
        }
        return false;
    }

    @Override
    public boolean batchOff(List<String> ids) {
        try {
            for (String id : ids) {
                ServiceInfo serviceInfo = getById(id);
                serviceInfo.setStatus(0);
                updateById(serviceInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    @Override
    public boolean batchOn(List<String> ids) {
        try {
            for (String id : ids) {
                ServiceInfo serviceInfo = getById(id);
                serviceInfo.setStatus(1);
                updateById(serviceInfo);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}




