package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 订单表
 * @TableName order_info
 */
@TableName(value ="order_info")
@Data
public class OrderInfo {
    /**
     * 订单ID
     */
    @TableId
    private Long id;

    /**
     * 订单编号
     */
    private String code;

    /**
     * 下单人用户ID（对应用户表的用户ID）
     */
    private Long orderUserId;

    /**
     * 订单详情ID
     */
    private Long orderInfoDetailsId;

    /**
     * 服务ID
     */
    private Long serviceId;

    /**
     * 服务老人（姓名）
     */
    private String serviceObjectName;

    /**
     * 联系人（姓名）
     */
    private String contactName;

    /**
     * 联系电话（多个用;分割）
     */
    private String contactMobile;

    /**
     * 详细地址
     */
    private String contactAddress;

    /**
     * 特殊提示（备注）
     */
    private String note;

    /**
     * 服务开始时间
     */
    private Date serviceStartTime;

    /**
     * 服务结束时间
     */
    private Date serviceEndTime;

    /**
     * 志愿者选派类型（1指定人员 2随机选派）
     */
    private Integer volunteerType;

    /**
     * 志愿者用户ID（对应用户表的用户ID）
     */
    private Long volunteerUserId;

    /**
     * 下单时间
     */
    private Date orderTime;

    /**
     * 订单金额
     */
    private Integer orderAmount;

    /**
     * 支付方式（1微信 2支付宝 3银联）
     */
    private Integer paymentMethod;

    /**
     * 支付状态（1已支付 0未支付）
     */
    private Integer paymentStatus;

    /**
     * 支付时间
     */
    private Date paymentTime;

    /**
     * 接单时间
     */
    private Date orderTakingTime;

    /**
     * 签到时间
     */
    private Date signInTime;

    /**
     * 签退时间（完成时间）
     */
    private Date signOutTime;

    /**
     * 是否有投诉（1有 0无）
     */
    private Integer complaintFlag;

    /**
     * 回访状态（1已回访 0未回访）
     */
    private Integer revisitStatus;

    /**
     * 回访记录
     */
    private String revisitRecord;

    /**
     * 订单状态（1待付款 2待接单 3待完成 4已完成 5已评价 6已关闭（未付款超时） 7已取消）
     */
    private Integer status;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}