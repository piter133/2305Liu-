package org.example.yyh.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.example.yyh.domain.Neighborhood;
import org.example.yyh.service.NeighborhoodService;
import org.example.yyh.mapper.NeighborhoodMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
* @author 无一
* @description 针对表【neighborhood(小区表)】的数据库操作Service实现
* @createDate 2025-09-08 14:57:50
*/
@Service
public class NeighborhoodServiceImpl extends ServiceImpl<NeighborhoodMapper, Neighborhood>
    implements NeighborhoodService{

    @Override
    public boolean importNeighborhoodExcel(List<String[]> dataFromExcelXlsx) {
        //1. 创建小区对象集合
        List<Neighborhood> list = new ArrayList<Neighborhood>();
        for (int i = 0; i < dataFromExcelXlsx.size(); i++) {
            if (dataFromExcelXlsx.get(i)[1] == null || dataFromExcelXlsx.get(i)[1].trim().isEmpty()){
                throw new RuntimeException("小区名称不允许为空，请修改后重新导入");
            }else{
                Neighborhood neighborhood = new Neighborhood();
                neighborhood.setName(dataFromExcelXlsx.get(i)[1]);// 小区名字
                neighborhood.setCreateTime(new Date());//创造时间
                neighborhood.setUpdateTime(new Date());//更新时间
                list.add(neighborhood);
            }
        }
        //2. 批量保存,调用继承的批量保存的方法
        boolean result = this.saveBatch(list);
        return result;
    }
}




