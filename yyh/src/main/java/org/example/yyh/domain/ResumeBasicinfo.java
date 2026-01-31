package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName resume_basicinfo
 */
@TableName(value ="resume_basicinfo")
@Data
public class ResumeBasicinfo {
    /**
     * 
     */
    @TableId(type = IdType.AUTO)
    private Integer basicinfoId;

    /**
     * 
     */
    private Integer applicantId;

    /**
     * 
     */
    private String realname;

    /**
     * 
     */
    private String gender;

    /**
     * 
     */
    private Date birthday;

    /**
     * 
     */
    private String currentLoc;

    /**
     * 
     */
    private String residentLoc;

    /**
     * 
     */
    private String telephone;

    /**
     * 
     */
    private String email;

    /**
     * 
     */
    private String jobIntension;

    /**
     * 
     */
    private String jobExperience;

    /**
     * 
     */
    private String headShot;
}