package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 志愿者图片表
 * @TableName volunteer_images
 */
@TableName(value ="volunteer_images")
@Data
public class VolunteerImages {
    /**
     * 主键
     */
    private Long id;

    /**
     * 志愿者Id
     */
    private Long volunteerId;

    /**
     * 证书
     */
    private String certificateImage;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;
}