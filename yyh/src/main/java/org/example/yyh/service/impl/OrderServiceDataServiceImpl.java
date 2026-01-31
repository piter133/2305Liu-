package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.OrderServiceData;
import org.example.yyh.service.OrderServiceDataService;
import org.example.yyh.mapper.OrderServiceDataMapper;
import org.springframework.stereotype.Service;

/**
* @author 无一
* @description 针对表【order_service_data(订单服务检查数据表)】的数据库操作Service实现
* @createDate 2025-09-21 21:25:36
*/
@Service
public class OrderServiceDataServiceImpl extends ServiceImpl<OrderServiceDataMapper, OrderServiceData>
    implements OrderServiceDataService{

}




