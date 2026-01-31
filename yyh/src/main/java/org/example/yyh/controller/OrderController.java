package org.example.yyh.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.common.Result;
import org.example.yyh.domain.OrderInfo;
import org.example.yyh.query.OrderInfoQuery;
import org.example.yyh.service.OrderInfoService;
import org.example.yyh.vo.OrderInfoVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order-info")
public class OrderController {

    @Autowired
    private OrderInfoService orderInfoService;

    //获取订单分页列表
    @PostMapping("/getOrderInfoList")
    public Result<Page<OrderInfoVO>> getOrderInfoList(@RequestBody OrderInfoQuery   query) {
        Page<OrderInfoVO> page = orderInfoService.getOrderInfoPage(query);
        return Result.ok(page,"查询订单分页数据成功");

    }

    @GetMapping("/getOrderInfo")
    public Result<OrderInfoVO> getOrderInfo(@RequestParam("oid") Long id) {
        OrderInfoVO orderInfoVO = orderInfoService.getOrderInfoDetail(id);
        return Result.ok(orderInfoVO,"查询订单数据成功");
    }
    //添加回访记录
    @PutMapping("visitRecords")
    public Result<String> addVisitRecords(@RequestBody OrderInfo orderInfo) {
        boolean result = orderInfoService.updateById(orderInfo);
        if (!result) {
            return Result.error("添加回访记录失败");
        }
        return Result.ok("添加回访记录成功");
    }

}
