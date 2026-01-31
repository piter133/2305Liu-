package org.example.yyh.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.OrderInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.example.yyh.query.OrderInfoQuery;
import org.example.yyh.vo.OrderInfoVO;

/**
* @author 无一
* @description 针对表【order_info(订单表)】的数据库操作Mapper
* @createDate 2025-09-21 21:21:48
* @Entity org.example.yyh.domain.OrderInfo
*/
public interface OrderInfoMapper extends BaseMapper<OrderInfo> {

    //获取订单信息分页
    Page<OrderInfoVO> getOrderInfoPage(Page<OrderInfoVO> page, OrderInfoQuery query);

    OrderInfoVO getOrderInfoDetail(Long id);
}




