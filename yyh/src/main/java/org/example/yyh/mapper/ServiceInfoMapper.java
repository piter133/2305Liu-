package org.example.yyh.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.ServiceInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 无一
* @description 针对表【service_info(服务表)】的数据库操作Mapper
* @createDate 2025-09-03 10:46:19
* @Entity org.example.yyh.domain.ServiceInfo
*/
public interface ServiceInfoMapper extends BaseMapper<ServiceInfo> {

    //分页查询服务信息
    Page<ServiceInfo> getServiceInfoPage(Page<ServiceInfo> page);

    //根据ID查询服务信息
    ServiceInfo getServiceInfoById(Long serviceInfoId);
}




