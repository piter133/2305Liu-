package org.example.yyh.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author new
 * @since 2023/6/29 18:03
 */
@Getter
@AllArgsConstructor
public enum YesNoEnum {

    YES(1, "是"),
    NO(0, "否"),
    ;

    private final Integer code;
    private final String text;

    public static YesNoEnum getEnum(Integer code) {
        YesNoEnum value = null;
        for (YesNoEnum temp : YesNoEnum.values()) {
            if (code.equals(temp.code)) {
                value = temp;
                break;
            }
        }
        return value;
    }

    public static YesNoEnum getEnum(String text) {
        YesNoEnum value = null;
        for (YesNoEnum temp : YesNoEnum.values()) {
            if (text.equals(temp.text)) {
                value = temp;
                break;
            }
        }
        return value;
    }
}
