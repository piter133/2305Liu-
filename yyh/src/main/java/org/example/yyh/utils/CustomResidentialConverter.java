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
public class CustomResidentialConverter implements Converter<Integer> {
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
        }else if(dataStringValue.equals("独居")){
            return 1;
        }else if(dataStringValue.equals("子女合住")){
            return 2;
        }else if(dataStringValue.equals("配偶合住")){
            return 3;
        }else if(dataStringValue.equals("其他")){
            return 4;
        }else {
           return null;
       }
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
            return new WriteCellData<>(CellDataTypeEnum.STRING,"独居");
        }else if (value == 2){
            return new WriteCellData<>(CellDataTypeEnum.STRING,"子女合住");
        }else if (value == 3){
            return new WriteCellData<>(CellDataTypeEnum.STRING,"配偶合住");
        }else if (value == 4){
            return new WriteCellData<>(CellDataTypeEnum.STRING,"其他");
        }else {
            return new WriteCellData<>(CellDataTypeEnum.STRING);
        }
//        String dateValue = SexEnum.getEnum(value).getText();
//        return new WriteCellData<>(dateValue);
    }
}
