package org.example.yyh.vo;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author lzj
 * @date 2023/6/20
 */
@Data
@Schema(description = "志愿者信息")
public class VolunteerVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 6438236017725009250L;

    @Schema(description = "id")
    @ExcelIgnore
    private String id;

    @Schema(description = "用户ID")
    @ExcelIgnore
    private String userId;

    @ExcelProperty(value = "序号", index = 0)
    @ColumnWidth(value = 7)
    private Integer rowIndex;

    @Schema(description = "姓名")
    @ExcelProperty(value = "姓名", index = 1)
    @ColumnWidth(value = 9)
    private String name;

    @Schema(description = "性别（1男 2女）")
    @ExcelProperty(value = "性别", index = 11)
    @ColumnWidth(value = 9)
    private Integer sex;

    @Schema(description = "民族")
    @ExcelProperty(value = "民族", index = 12)
    @ColumnWidth(value = 15)
    private String nation;

    @Schema(description = "年龄")
    @ExcelProperty(value = "年龄", index = 3)
    @ColumnWidth(value = 9)
    private Integer age;

    @Schema(description = "星级")
    @ExcelProperty(value = "星级", index = 4)
    @ColumnWidth(value = 9)
    private String star;

    @Schema(description = "投诉")
    private String complaints;

    @Schema(description = "服务累计时长")
    @ExcelProperty(value = "累计时长", index = 5)
    @ColumnWidth(value = 12)
    private String cumulativeDuration;

    @Schema(description = "累计单数")
    @ExcelProperty(value = "累计接单", index = 6)
    @ColumnWidth(value = 12)
    private String cumulativeSingular;

    @Schema(description = "身份证号")
    @ExcelProperty(value = "身份证号", index = 13)
    @ColumnWidth(value = 20)
    private String idCard;

    @Schema(description = "手机号码")
    @ExcelProperty(value = "手机号", index = 2)
    @ColumnWidth(value = 16)
    private String mobile;

    @Schema(description = "家庭住址")
    @ExcelProperty(value = "家庭住址", index = 14)
    @ColumnWidth(value = 50)
    private String address;

    @Schema(description = "所属社区名称")
    private String communityName;

    @Schema(description = "服务时段开始时间")
    private String serviceStartHour;

    @Schema(description = "服务时段结束时间")
    private String serviceEndHour;

    @Schema(description = "是否持证（1是 0否）")
    @ExcelProperty(value = "是否持证(养老护理员职业技能证书)", index = 7)
    @ColumnWidth(value = 48)
    private Integer certificateFlag;

    @Schema(description = "是否愿意周末接单（1是 0否）")
    @ExcelProperty(value = "是否愿意周末接单", index = 15)
    @ColumnWidth(value = 25)
    private Integer weekendsTakeOrders;

    @Schema(description = "服务类型id")
    private List<String> serviceTypeId;

    @Schema(description = "服务类型")
    @ExcelProperty(value = "服务类型", index = 8)
    @ColumnWidth(value = 25)
    private List<String> serviceType;

    @Schema(description = "服务内容id")
    private List<String> serviceContentId;

    @Schema(description = "服务内容")
    @ExcelProperty(value = "服务内容", index = 9)
    @ColumnWidth(value = 50)
    private List<String> serviceContent;

    @Schema(description = "证书")
    private List<String> certificateImage;

    @Schema(description = "身份证正面")
    private String idCardFrontImage;

    @Schema(description = "身份证背面")
    private String idCardBackImage;

    @Schema(description = "身份证手持")
    private String idCardHolderImage;

    @Schema(description = "审核状态（0未审核 1审核通过 2审核未通过 3拉黑）")
    @ExcelProperty(value = "审核状态", index = 10)
    @ColumnWidth(value = 12)
    private Integer auditStatus;

    @Schema(description = "来源（1自己申请、2手动添加）")
    private Integer source;

    @Schema(description = "创建人ID")
    private String createUserId;

    @Schema(description = "创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @Schema(description = "修改时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;

}
