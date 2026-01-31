package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @TableName t_member
 */
@TableName(value ="t_member")
@Data
@Schema(description = "会员表")
public class Member {
    /**
     * id列
     */
    @TableId
    @Schema(description = "id列")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;

    /**
     * 地址
     */
    @Schema(description = "地址")
    private String address;

    /**
     * 会员等级
     */
    @Schema(description = "会员等级")
    private Integer vip;
}