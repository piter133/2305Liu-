package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.ServiceContent;
import org.example.yyh.service.ServiceContentService;
import org.example.yyh.mapper.ServiceContentMapper;
import org.springframework.stereotype.Service;

/**
* @author 无一
* @description 针对表【service_content(服务内容表（初始化数据）)】的数据库操作Service实现
* @createDate 2025-09-04 09:23:35
*/
@Service
public class ServiceContentServiceImpl extends ServiceImpl<ServiceContentMapper, ServiceContent>
    implements ServiceContentService{

}




