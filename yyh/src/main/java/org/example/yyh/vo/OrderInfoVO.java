package org.example.yyh.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.example.yyh.domain.OrderServiceData;
import org.example.yyh.domain.OrderServiceEvaluate;
import org.example.yyh.domain.OrderServiceImage;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
@Schema(description = "订单信息")
public class OrderInfoVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 7329007891167618083L;
    @Schema(description = "订单Id")
    private String id;

    @Schema(description = "订单编号")
    private String code;

    @Schema(description = "下单人用户ID（对应用户表的用户ID）")
    private String orderUserId;

    @Schema(description = "订单详情ID")
    private String orderInfoDetailsId;

    @Schema(description = "服务ID")
    private String serviceId;

    @Schema(description = "服务类型")
    private String serviceType;

    @Schema(description = "服务内容")
    private String serviceContent;

    @Schema(description = "服务简介")
    private String introduction;

    @Schema(description = "服务详情")
    private String details;

    @Schema(description = "宣传缩略图片")
    private String promotionalImage;

    @Schema(description = "定价")
    private Integer price;

    @Schema(description = "服务老人（姓名）")
    private String serviceObjectName;

    @Schema(description = "联系人")
    private String contactName;

    @Schema(description = "联系人电话（多个用;分割）")
    private String contactMobile;

    @Schema(description = "详细地址")
    private String contactAddress;

    @Schema(description = "特殊提示（备注）")
    private String note;

    @Schema(description = "服务开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date serviceStartTime;

    @Schema(description = "服务结束时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date serviceEndTime;

    @Schema(description = "志愿者选派类型（1指定人员 2随机选派）")
    private Integer volunteerType;

    @Schema(description = "志愿者用户ID（对应用户表的用户ID）")
    private String volunteerUserId;

    @Schema(description = "志愿者用户姓名")
    private String volunteerName;

    @Schema(description = "志愿者手机号")
    private String volunteerMobile;

    @Schema(description = "下单时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date orderTime;

    @Schema(description = "订单金额")
    private BigDecimal orderAmount;

    @Schema(description = "支付方式（1微信支付 2支付宝 3银联）")
    private Integer paymentMethod;

    @Schema(description = "支付状态（1已支付 0未支付）")
    private Integer paymentStatus;

    @Schema(description = "支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date paymentTime;

    @Schema(description = "接单时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date orderTakingTime;

    @Schema(description = "签到时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signInTime;

    @Schema(description = "签退时间（完成时间）")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signOutTime;

    @Schema(description = "是否有投诉（1有 0无）")
    private Integer complaintFlag;

    @Schema(description = "回访状态（1已回访 0未回访）")
    private Integer revisitStatus;

    @Schema(description = "回访记录")
    private String revisitRecord;

    @Schema(description = "订单状态（1待付款 2待接单 3待完成 4已完成 5已评价 6已关闭（未付款超时） 7已取消）")
    private Integer status;

    @Schema(description = "订单评价")
    private OrderServiceEvaluate orderServiceEvaluate;

    @Schema(description = "订单服务检查数据")
    private OrderServiceData orderServiceData;

    @Schema(description = "订单服务照片")
    private List<OrderServiceImage> imageList;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
}
