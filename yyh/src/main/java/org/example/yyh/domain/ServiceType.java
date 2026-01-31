package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 服务类型表（初始化数据）
 * @TableName service_type
 */
@TableName(value ="service_type")
@Data
public class ServiceType {
    /**
     * 服务类型ID
     */
    @TableId
    private Long id;

    /**
     * 服务类型名称
     */
    private String name;

    /**
     * 排序号
     */
    private Integer sequence;
}