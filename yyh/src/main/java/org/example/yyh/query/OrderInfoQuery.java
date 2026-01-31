package org.example.yyh.query;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author yebo
 * @date 2023/6/20 16:32
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "订单信息查询对象")
public class OrderInfoQuery {
    @Schema(description = "页码")
    private Integer page;

    @Schema(description = "每页数量")
    private Integer limit;

    @Schema(description = "订单编号")
    private String code;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "联系人电话（多个用;分割）")
    private String contactMobile;

    @Schema(description = "订单状态（1待付款 2待接单 3待完成 4已完成 5已评价 6已关闭（未付款超时） 7已取消）")
    private Integer status;

    @Schema(description = "下单时间")
    private String orderTime;

    @Schema(description = "下单日期")
    private String orderDate;

    @Schema(description = "服务类型内容")
    private String serviceType;

    @Schema(description = "志愿者姓名")
    private String volunteerName;

    @Schema(description = "志愿者手机号")
    private String volunteerMobile;

    @Schema(description = "下单人用户ID")
    private String orderUserId;

    @Schema(description = "志愿者用户ID（对应用户表的用户ID）")
    private String volunteerUserId;


}
