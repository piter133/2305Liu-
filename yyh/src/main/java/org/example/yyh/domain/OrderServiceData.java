package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 订单服务检查数据表
 * @TableName order_service_data
 */
@TableName(value ="order_service_data")
@Data
public class OrderServiceData {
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
     * 血压
     */
    private String bloodPressure;

    /**
     * 血糖
     */
    private String bloodGlucose;

    /**
     * 血脂
     */
    private String bloodFat;

    /**
     * 心率
     */
    private String heartRate;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}