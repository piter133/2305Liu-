package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 订单评价表
 * @TableName order_service_evaluate
 */
@TableName(value ="order_service_evaluate")
@Data
public class OrderServiceEvaluate {
    /**
     * 主键
     */
    @TableId
    private Long id;

    /**
     * 订单ID
     */
    private Long orderId;

    /**
     * 等级
     */
    private Integer level;

    /**
     * 评语
     */
    private String comment;

    /**
     * 是否匿名
     */
    private Integer anonymousFlag;

    /**
     * 评价人用户ID
     */
    private Long userId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}