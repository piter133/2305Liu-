package org.example.yyh.vo;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author new
 * @since 2023/6/26 18:59
 */
@Getter
@AllArgsConstructor
public enum SexEnum {
    M(1,"男"),
    F(2,"女"),
    ;

    private final Integer code;
    private final String text;

    public static SexEnum getEnum(Integer code) {
        SexEnum value = null;
        for (SexEnum temp : SexEnum.values()) {
            if (code.equals(temp.code)) {
                value = temp;
                break;
            }
        }
        return value;
    }

    public static SexEnum getEnum(String text) {
        SexEnum value = null;
        for (SexEnum temp : SexEnum.values()) {
            if (text.equals(temp.text)) {
                value = temp;
                break;
            }
        }
        return value;
    }

}
