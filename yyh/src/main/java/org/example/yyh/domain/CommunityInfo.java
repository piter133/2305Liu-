package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName community_info
 */
@TableName(value ="community_info")
@Data
public class CommunityInfo {
    /**
     * 社区ID
     */
    @TableId
    private Long id;

    /**
     * 社区名称
     */
    private String communityName;

    /**
     * 社区范围经度
     */
    private Double longitude;

    /**
     * 社区范围纬度
     */
    private Double latitude;

    /**
     * 社区范围半径
     */
    private Double rangeRadius;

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