package com.example.student_innovation.result;

import lombok.Data;

import java.io.Serializable;

/**
 * 后端统一返回结果
 * @param <T>
 */
@Data
public class Result<T> implements Serializable {

    private String code; //编码：200成功，400和其它数字为失败
    private String message; //错误信息
    private T data; //数据

    public static <T> Result<T> success(String  message) {
        Result<T> result = new Result<T>();
        result.message=message;
        result.code = "200";
        return result;
    }

    public static <T> Result<T> success(String message,T object) {
        Result<T> result = new Result<T>();
        result.message=message;
        result.data = object;
        result.code = "200";
        return result;
    }

    public static <T> Result<T> error(String msg) {
        Result result = new Result();
        result.message = msg;
        result.code = "400";
        return result;
    }

}
