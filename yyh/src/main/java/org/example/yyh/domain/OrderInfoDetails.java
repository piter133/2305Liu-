package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName order_info_details
 */
@TableName(value ="order_info_details")
@Data
public class OrderInfoDetails {
    /**
     * 订单详情ID
     */
    @TableId
    private Long id;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 服务类型
     */
    private String serviceType;

    /**
     * 服务内容
     */
    private String serviceContent;

    /**
     * 服务简介
     */
    private String introduction;

    /**
     * 服务详情
     */
    private String details;

    /**
     * 宣传缩略图片
     */
    private String promotionalImage;

    /**
     * 定价
     */
    private Integer price;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}