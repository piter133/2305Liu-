package org.example.yyh.domain;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Data;
import org.example.yyh.utils.*;

/**
 * 档案表
 * @TableName archive
 */
@TableName(value ="archive")
@Data
public class Archive {
    /**
     * 主键
     */
    @TableId
    @JsonSerialize(using = ToStringSerializer.class)
    @ExcelIgnore
    private Long id;

    @ExcelProperty(value = "序号")
    @ColumnWidth(value = 7)
    @TableField(exist = false)
    private Integer rowIndex;
    /**
     * 姓名
     */
    @ExcelProperty("姓名")
    private String name;

    /**
     * 性别（1男 2女）
     */
    @ExcelProperty( value="性别",converter = CustomSexConverter.class)
    private Integer sex;

    /**
     * 年龄
     */
    @ExcelProperty("年龄")
    private Integer age;

    /**
     * 身份证号
     */
    @ExcelProperty("身份证号")
    @ColumnWidth(value = 20)
    private String idCard;

    /**
     * 联系电话
     */
    @ExcelProperty("联系电话")
    @ColumnWidth(value = 16)
    private String mobile;

    /**
     * 小区名称
     */
    @ExcelProperty("居住小区")
    @ColumnWidth(value = 25)
    private String neighborhood;

    /**
     * 居住地址
     */
    @ExcelProperty("居住地址")
    @ColumnWidth(value = 15)
    private String address;

    /**
     * 居住状态（1独居 2子女合住 3配偶合住 4其它）
     */
    @ExcelProperty(value="居住状态", converter = CustomResidentialConverter.class)
    @ColumnWidth(value = 15)
    private Integer residentialStatus;

    /**
     * 自理情况（1能自理 2需看护）
     */
    @ExcelProperty( value="自理情况",converter = CustomSelfCareConverter.class)
    @ColumnWidth(value = 15)
    private Integer selfCareSituation;

    /**
     * 过敏药物
     */
    @ExcelProperty("过敏药物")
    @ColumnWidth(value = 15)
    private String allergicDrugs;

    /**
     * 既往病史
     */
    @ExcelProperty("既往病史")
    @ColumnWidth(value = 15)
    private String pastMedicalHistory;

    /**
     * 是否有医疗保险（1有 0无）
     */
    @ExcelProperty(value="医疗保险", converter = CustomMedicallnsuranceConverter.class)
    @ColumnWidth(value = 15)
    private Integer medicalInsurance;

    /**
     * 婚姻状况（1未婚、2已婚、3离异、4丧偶）
     */
    @ExcelProperty(value="婚姻状况", converter = CustomMaritalConverter.class)
    @ColumnWidth(value = 15)
    private Integer maritalStatus;

    /**
     * 创建人ID
     */
    @ExcelIgnore
    private Long createUserId;

    /**
     * 创建时间
     */
    @ExcelIgnore
    private Date createTime;

    /**
     * 修改时间
     */
    @ExcelIgnore
    private Date updateTime;
}