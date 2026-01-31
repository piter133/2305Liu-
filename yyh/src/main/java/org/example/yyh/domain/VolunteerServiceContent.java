package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 志愿者服务内容表
 * @TableName volunteer_service_content
 */
@TableName(value ="volunteer_service_content")
@Data
public class VolunteerServiceContent {
    /**
     * 主键
     */
    @TableId
    private Long id;

    /**
     * 志愿者用户ID
     */
    private Long volunteerUserId;

    /**
     * 服务类型ID
     */
    private Long serviceTypeId;

    /**
     * 服务内容ID
     */
    private Long serviceContentId;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}