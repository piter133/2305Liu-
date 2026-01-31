package org.example.yyh.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.example.yyh.domain.Volunteer;
import com.baomidou.mybatisplus.extension.service.IService;
import org.example.yyh.query.VolunteerQuery;
import org.example.yyh.vo.VolunteerVO;

/**
* @author 无一
* @description 针对表【volunteer(志愿者表)】的数据库操作Service
* @createDate 2025-09-11 14:49:12
*/
public interface VolunteerService extends IService<Volunteer> {

    Page<VolunteerVO> getVolunteerPage(VolunteerQuery volunteerQuery);


    //添加志愿者
    boolean addVolunteer(VolunteerVO volunteerVO);


    VolunteerVO getVolunteerDetailsById(Long id);


    //编辑志愿者
    boolean editVolunteer(VolunteerVO volunteerVO);

    //导出志愿者Excel
    void exportExcel(VolunteerQuery volunteerQuery);
}
