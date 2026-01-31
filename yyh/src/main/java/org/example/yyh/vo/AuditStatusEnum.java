package org.example.yyh.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author new
 * @since 2023/7/14 10:49
 */
@Getter
@AllArgsConstructor
public enum AuditStatusEnum {

    //（0未审核 1审核通过 2审核未通过 3拉黑）

    UNAUDITED(0,"未审核"),
    APPROVED(1,"审核通过"),
    REJECT(2,"审核通过"),
    BLACKLIST(3,"拉黑"),
    ;

    private Integer code;
    private String text;

    public static AuditStatusEnum getEnum(Integer code) {
        AuditStatusEnum value = null;
        for (AuditStatusEnum temp : AuditStatusEnum.values()) {
            if (code.equals(temp.code)) {
                value = temp;
                break;
            }
        }
        return value;
    }

    public static AuditStatusEnum getEnum(String text) {
        AuditStatusEnum value = null;
        for (AuditStatusEnum temp : AuditStatusEnum.values()) {
            if (text.equals(temp.text)) {
                value = temp;
                break;
            }
        }
        return value;
    }
}
