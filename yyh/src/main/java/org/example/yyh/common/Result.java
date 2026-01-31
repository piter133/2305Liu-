package org.example.yyh.common;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author new
 * @date 2023/6/7 18:12
 */
@Data
@Schema(description = "响应")
public class Result<T> implements Serializable {
    private static final long serialVersionUID = -5918267741936340949L;
    @Schema(description = "编码 200表示成功，其他值表示失败")
    private int code = 200;

    @Schema(description = "消息内容")
    private String msg = "success";

    @Schema(description = "响应数据")
    private T data;

    public static <T> Result<T> ok() {
        return ok(null);
    }

    public static <T> Result<T> ok(String msg) {
        Result<T> result = new Result<>();
        result.setMsg(msg);//自定义成功的消息提示
        return result;
    }
    public static <T> Result<T> ok(T data) {
        Result<T> result = new Result<>();
        result.setData(data);
        return result;
    }

    public static <T> Result<T> ok(T data,String msg) {
        Result<T> result = new Result<>();
        result.setData(data);//设置响应数据
        result.setMsg(msg);//自定义成功的消息提示
        return result;
    }

    public static <T> Result<T> error() {return error(ErrorCode.INTERNAL_SERVER_ERROR);}

    public static <T> Result<T> error(String msg) {return error(ErrorCode.INTERNAL_SERVER_ERROR.getCode(), msg);}

    public static <T> Result<T> error(ErrorCode errorCode) {return error(errorCode.getCode(), errorCode.getMsg());}

    public static <T> Result<T> error(int code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
}
