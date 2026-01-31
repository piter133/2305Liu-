package org.example.yyh.utils;

import com.alibaba.excel.converters.Converter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.GlobalConfiguration;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.metadata.property.ExcelContentProperty;
import org.example.yyh.vo.SexEnum;

/**
 * @description:
 * @author: 影子
 * @version: 1.0
 **/
public class CustomMaritalConverter implements Converter<Integer> {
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
        if(dataStringValue == null){
            return null;
        }else if(dataStringValue.equals("未婚")){
            return 1;
        }else if(dataStringValue.equals("已婚")){
            return 2;
        }else if(dataStringValue.equals("离异")){
            return 3;
       }else if(dataStringValue.equals("丧偶")){
           return 4;
       }else {
           return null;
       }
        //return dataStringValue == null ? null : SexEnum.getEnum(dataStringValue).getCode();
    }

    /**
     * 这里是写的时候会调用 不用管
     *
     * @return
     */
    @Override
    public WriteCellData<Integer> convertToExcelData(Integer value, ExcelContentProperty contentProperty, GlobalConfiguration globalConfiguration) {
       if (value == null){
           return new WriteCellData<>(CellDataTypeEnum.STRING);
       }else if (value == 1){
           return new WriteCellData<>(CellDataTypeEnum.STRING, "未婚");
       }else if (value == 2){
           return new WriteCellData<>(CellDataTypeEnum.STRING, "已婚");
       }else if (value == 3){
           return new WriteCellData<>(CellDataTypeEnum.STRING, "离异");
       }else if (value == 4){
           return new WriteCellData<>(CellDataTypeEnum.STRING, "丧偶");
       }else {
           return new WriteCellData<>(CellDataTypeEnum.STRING);
       }
    }
}
