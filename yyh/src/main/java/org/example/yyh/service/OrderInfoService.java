package org.example.yyh.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.OrderInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.yyh.query.OrderInfoQuery;
import org.example.yyh.vo.OrderInfoVO;

/**
* @author 无一
* @description 针对表【order_info(订单表)】的数据库操作Service
* @createDate 2025-09-21 21:21:48
*/
public interface OrderInfoService extends IService<OrderInfo> {

    Page<OrderInfoVO> getOrderInfoPage(OrderInfoQuery query);


    OrderInfoVO getOrderInfoDetail(Long id);
}
