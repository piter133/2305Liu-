package org.example.yyh.mapper;



import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Param;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.example.yyh.domain.Volunteer;
import org.example.yyh.query.VolunteerQuery;
import org.example.yyh.vo.VolunteerVO;

/**
* @author 无一
* @description 针对表【volunteer(志愿者表)】的数据库操作Mapper
* @createDate 2025-09-11 14:49:12
* @Entity org.example.yyh.domain.Volunteer
*/
public interface VolunteerMapper extends BaseMapper<Volunteer> {
    /**
     * 一条SQL实现分页查询志愿者信息，包含服务类型、服务内容、证书图片等关联信息
     */
    Page<VolunteerVO> selectVolunteerPageWithAllDetails(Page<VolunteerVO> page, @Param("query") VolunteerQuery query);


    //根据志愿者ID获取志愿者详情
    VolunteerVO getVolunteerDetailsById(Long id);
}




