package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 志愿者表
 * @TableName volunteer
 */
@TableName(value ="volunteer")
@Data
public class Volunteer {
    /**
     * 主键
     */
    @TableId
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别（1男 2女）
     */
    private Integer sex;

    /**
     * 民族
     */
    private String nation;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 身份证号
     */
    private String idCard;

    /**
     * 手机号码
     */
    private String mobile;

    /**
     * 家庭住址
     */
    private String address;

    /**
     * 服务时段开始时间
     */
    private String serviceStartHour;

    /**
     * 服务时段结束时间
     */
    private String serviceEndHour;

    /**
     * 星级(所有接单评分的均值)
     */
    private String star;

    /**
     * 服务累计时长(已完成订单的服务时长之和)
     */
    private String cumulativeDuration;

    /**
     * 累计单数
     */
    private Integer cumulativeSingular;

    /**
     * 是否持证（1是 0否）
     */
    private Integer certificateFlag;

    /**
     * 是否愿意周末接单（1是 0否）
     */
    private Integer weekendsTakeOrders;

    /**
     * 身份证正面
     */
    private String idCardFrontImage;

    /**
     * 身份证背面
     */
    private String idCardBackImage;

    /**
     * 身份证手持
     */
    private String idCardHolderImage;

    /**
     * 审核状态（0未审核 1审核通过 2审核未通过 3拉黑）
     */
    private Integer auditStatus;

    /**
     * 来源（1自己申请、2手动添加）
     */
    private Integer source;

    /**
     * 创建人ID
     */
    private Long createUserId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}