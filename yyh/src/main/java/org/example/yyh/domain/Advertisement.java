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
 * 广告表
 * @TableName advertisement
 */
@TableName(value ="advertisement")
@Data
public class Advertisement {
    /**
     * 广告ID
     */
    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 广告标题
     */
    private String title;

    /**
     * 投放页面（1banner）
     */
    private Integer launchPage;

    /**
     * 广告图片
     */
    private String picture;

    /**
     * 状态（0停用  1启用）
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
}