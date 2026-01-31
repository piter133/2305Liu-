package org.example.yyh.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.ServiceInfo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.io.Serializable;
import java.util.List;

/**
* @author 无一
* @description 针对表【service_info(服务表)】的数据库操作Service
* @createDate 2025-09-03 10:46:19
*/
public interface ServiceInfoService extends IService<ServiceInfo> {



    Page<ServiceInfo> getServiceInfoPage(Page<ServiceInfo> page);

    //添加服务信息
    boolean addServiceInfo(ServiceInfo serviceInfo);


    ServiceInfo getServiceInfoById(Long serviceInfoId);

    boolean updateServiceInfo(ServiceInfo serviceInfo);

    //批量下架
    boolean batchOff(List<String> ids);

    boolean batchOn(List<String> ids);
}
