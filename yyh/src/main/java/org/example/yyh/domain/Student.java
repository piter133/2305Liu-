package org.example.yyh.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@TableName("t_student")
public class Student {
    @TableId(value = "stuid",type = IdType.AUTO)//表示主键的生成策略是自增的
    private Long stuid;
    private Long StuNo;
    private String stuName;
    private String className;
    private Integer age;
    private String telephone;
}
