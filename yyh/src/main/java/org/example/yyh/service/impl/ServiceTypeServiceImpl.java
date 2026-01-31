package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.ServiceType;
import org.example.yyh.service.ServiceTypeService;
import org.example.yyh.mapper.ServiceTypeMapper;
import org.springframework.stereotype.Service;

/**
* @author 无一
* @description 针对表【service_type(服务类型表（初始化数据）)】的数据库操作Service实现
* @createDate 2025-09-03 14:31:48
*/
@Service
public class ServiceTypeServiceImpl extends ServiceImpl<ServiceTypeMapper, ServiceType>
    implements ServiceTypeService{

}




