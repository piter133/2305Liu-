package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.OrderInfo;
import org.example.yyh.query.OrderInfoQuery;
import org.example.yyh.service.OrderInfoService;
import org.example.yyh.mapper.OrderInfoMapper;
import org.example.yyh.vo.OrderInfoVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
* @author 无一
* @description 针对表【order_info(订单表)】的数据库操作Service实现
* @createDate 2025-09-21 21:21:48
*/
@Service
public class OrderInfoServiceImpl extends ServiceImpl<OrderInfoMapper, OrderInfo>
    implements OrderInfoService{

    @Autowired
    private OrderInfoMapper orderInfoMapper;

    @Override
    public Page<OrderInfoVO> getOrderInfoPage(OrderInfoQuery query) {
        //1. 创建分页对象
        Page<OrderInfoVO> page = new Page<>(query.getPage(), query.getLimit());
         orderInfoMapper.getOrderInfoPage(page, query);
        return page;
    }

    @Override
    public OrderInfoVO getOrderInfoDetail(Long id) {
        return orderInfoMapper.getOrderInfoDetail(id);
    }

}




