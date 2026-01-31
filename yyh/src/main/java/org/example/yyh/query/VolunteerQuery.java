package org.example.yyh.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(description = "志愿者列表查询对象" )

public class VolunteerQuery {
    @Schema(description = "页码" )
    private Integer page;
    @Schema(description = "每页数量" )
    private Integer limit;
    @Schema(description = "姓名" )
    private String name;
    @Schema(description = "手机号" )
    private String mobile;
    @Schema(description = "审核状态" )
    private Integer auditStatus;
}
