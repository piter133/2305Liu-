package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

/**
 * 服务表
 * @TableName service_info
 */
@TableName(value ="service_info")
@Data
public class ServiceInfo {
    /**
     * 主键
     */
    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 服务类型ID
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long serviceTypeId;

    /**
     * 服务内容ID
     */
    @JsonSerialize(using = ToStringSerializer.class)
    private Long serviceContentId;

    /**
     * 服务简介
     */
    private String introduction;

    /**
     * 服务详情
     */
    private String details;

    /**
     * 宣传图片
     */
    private String promotionalImage;

    /**
     * 缩略图片
     */
    private String promotionalLogo;

    /**
     * 定价
     */
    private Integer price;

    /**
     * 是否对志愿者开放（1是 0否）
     */
    private Integer volunteerOpenFlag;

    /**
     * 是否需要持证接单（1是 0否）
     */
    private Integer certificateFlag;

    /**
     * 状态（1上架 0未上架）
     */
    private Integer status;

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

    //新增两个字段
    @TableField(exist = false)
    private String serviceType;//类型的名称


    @TableField(exist = false)//表示不存在的数据库字段
    private String serviceContent;
}