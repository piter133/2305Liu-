package org.example.yyh.service;

import org.example.yyh.domain.Neighborhood;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 无一
* @description 针对表【neighborhood(小区表)】的数据库操作Service
* @createDate 2025-09-08 14:57:50
*/
public interface NeighborhoodService extends IService<Neighborhood> {

    // 导入小区Excel文件
    boolean importNeighborhoodExcel(List<String[]> dataFromExcelXlsx);
}
