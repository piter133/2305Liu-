package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import lombok.Data;

/**
 * 用户表
 * @TableName user
 */
@TableName(value ="user")
@Data
public class User {
    /**
     * 用户ID
     */
    @TableId
    private Long id;

    /**
     * 账号
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 密码加盐
     */
    private String salt;

    /**
     * 姓名（微信昵称）
     */
    private String name;

    /**
     * 手机号
     */
    private String mobile;

    /**
     * 邮箱
     */
    private String mail;

    /**
     * 微信登录标识
     */
    private String openId;

    /**
     * 头像
     */
    private String avatar;

    /**
     * 角色（1管理员 2普通用户）
     */
    private Integer roles;

    /**
     * 状态（1启用 0停用）
     */
    private Integer status;

    /**
     * 社区名称
     */
    private String communityName;

    /**
     * 是否长辈版字体（1是 0否）
     */
    private Integer fontBigFlag;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 修改时间
     */
    private Date updateTime;

    @TableField(exist = false)
    //默认地址
    private String defaultAddress;
}