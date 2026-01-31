package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 
 * @TableName t_product
 */
@TableName(value ="t_product")
@Data
@Schema(description = "商品表")
public class Product {
    /**
     * 主键ID
     */
    @TableId
    @Schema(description = "id列")
    private Long id;

    /**
     * 商品名称
     */
    @Schema(description = "商品名称")
    private String name;

    /**
     * 价格
     */
    @Schema(description = "商品价格")
    private Integer price;

    /**
     * 版本号
     */
    @Schema(description = "版本号")
    private Integer version;
}