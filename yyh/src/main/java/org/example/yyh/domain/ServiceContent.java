package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;

/**
 * 服务内容表（初始化数据）
 * @TableName service_content
 */
@TableName(value ="service_content")
@Data
public class ServiceContent {
    /**
     * 主键
     */
    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long serviceContentId;

    /**
     * 服务内容
     */
    private String serviceContentName;

    /**
     * 服务类型ID
     */
    private Long serviceTypeId;

    /**
     * 排序号
     */
    private Integer sequence;
}