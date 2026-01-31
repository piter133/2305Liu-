package org.example.yyh.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import com.fhs.core.trans.vo.TransPojo;
//import com.neu.healthy.enums.AuditStatusEnum;
//import com.neu.healthy.system.enums.YesNoEnum;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author new
 * @since 2023/6/29 13:48
 */
@Data
public class VolunteerExcelVO implements Serializable, TransPojo {
    @Serial
    private static final long serialVersionUID = 2675434907064702987L;

    /**
     * 本属性对于导出无用，只是用于翻译
     */
    @ExcelIgnore
    private Long id;
    @ExcelIgnore
    private Long userId;

    @ExcelProperty(value = "序号", index = 0)
    @ColumnWidth(value = 7)
    private Integer rowIndex;

    /**
     * 姓名
     */
    @ExcelProperty(value = "姓名", index = 1)
    @ColumnWidth(value = 9)
    private String name;

    /**
     * 手机号
     */
    @ExcelProperty(value = "手机号", index = 2)
    @ColumnWidth(value = 16)
    private String mobile;

    /**
     * 年龄
     */
    @ExcelProperty(value = "年龄", index = 3)
    @ColumnWidth(value = 9)
    private Integer age;

    /**
     * 星级
     */
    @ExcelProperty(value = "星级", index = 4)
    @ColumnWidth(value = 9)
    private String star;

    /**
     * 累计时长
     */
    @ExcelProperty(value = "累计时长", index = 5)
    @ColumnWidth(value = 12)
    private String cumulativeDuration;

    /**
     * 累计接单
     */
    @ExcelProperty(value = "累计接单", index = 6)
    @ColumnWidth(value = 12)
    private String cumulativeSingular;

    //是否持证(养老护理员职业技能证书)
    @ExcelProperty(value = "是否持证(养老护理员职业技能证书)", index = 7, converter = CertificateFlagConvert.class)
    @ColumnWidth(value = 48)
    private Integer certificateFlag;
    //服务类型
    @ExcelProperty(value = "服务类型", index = 8)
    @ColumnWidth(value = 25)
    private String serviceType;
    //服务内容
    @ExcelProperty(value = "服务内容", index = 9)
    @ColumnWidth(value = 50)
    private String serviceContent;


    @ExcelProperty(value = "审核状态", index = 10, converter = AuditStatusConvert.class)
    @ColumnWidth(value = 12)
    private Integer auditStatus;


    //性别
    //@ExcelProperty(value = "性别", index = 11, converter = ArchiveExcelVo.SexConvert.class)
    @ExcelProperty(value = "性别", index = 11)
    @ColumnWidth(value = 9)
    private Integer sex;
    //民族
    @ExcelProperty(value = "民族", index = 12)
    @ColumnWidth(value = 15)
    private String nation;

    //身份证号
    /**
     * 身份证号
     */
    @ExcelProperty(value = "身份证号", index = 13)
    @ColumnWidth(value = 20)
    private String idCard;
    //家庭住址
    /**
     * 家庭住址
     */
    @ExcelProperty(value = "家庭住址", index = 14)
    @ColumnWidth(value = 50)
    private String address;
    //是否愿意周末接单
    @ExcelProperty(value = "是否愿意周末接单", index = 15, converter = CertificateFlagConvert.class)
    @ColumnWidth(value = 25)
    private Integer weekendsTakeOrders;


    public static class SexConvert implements Converter<Integer> {
        @Override
        public Class<Integer> supportJavaTypeKey() {
            return Integer.class;
        }

        @Override
        public CellDataTypeEnum supportExcelTypeKey() {
            return CellDataTypeEnum.STRING;
        }

        @Override
        public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
            String dataStringValue = cellData.getStringValue();
            return dataStringValue == null ? null : SexEnum.getEnum(dataStringValue).getCode();
        }

        @Override
        public WriteCellData<Integer> convertToExcelData(Integer value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
            String dateValue = SexEnum.getEnum(value).getText();
            return new WriteCellData<>(dateValue);
        }
    }

    public static class CertificateFlagConvert implements Converter<Integer> {

        @Override
        public Class<?> supportJavaTypeKey() {
            return Integer.class;
        }

        @Override
        public CellDataTypeEnum supportExcelTypeKey() {
            return CellDataTypeEnum.STRING;
        }

        @Override
        public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
            String dataStringValue = cellData.getStringValue();
            return dataStringValue == null ? null : YesNoEnum.getEnum(dataStringValue).getCode();
            //return null;
        }

        @Override
        public WriteCellData<?> convertToExcelData(Integer value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
            String dateValue = YesNoEnum.getEnum(value).getText();
            return new WriteCellData<>(dateValue);
           // return null;
        }
    }

    public static class AuditStatusConvert implements Converter<Integer> {

        @Override
        public Class<?> supportJavaTypeKey() {
            return Integer.class;
        }

        @Override
        public CellDataTypeEnum supportExcelTypeKey() {
            return CellDataTypeEnum.STRING;
        }

        @Override
        public Integer convertToJavaData(ReadCellData<?> cellData, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
            String dataStringValue = cellData.getStringValue();
            return dataStringValue == null ? null : AuditStatusEnum.getEnum(dataStringValue).getCode();
            //return null;
        }

        @Override
        public WriteCellData<?> convertToExcelData(Integer value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
            String dateValue = AuditStatusEnum.getEnum(value).getText();
            return new WriteCellData<>(dateValue);
          //  return null;
        }
    }
}
