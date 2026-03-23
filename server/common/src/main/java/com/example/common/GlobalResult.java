package com.example.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.io.Serializable;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GlobalResult<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private int code;
    private String message;
    private T data;
    private long timestamp;

    private GlobalResult() {
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> GlobalResult<T> success() {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMessage(ResultCode.SUCCESS.getMessage());
        return result;
    }

    public static <T> GlobalResult<T> success(T data) {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMessage(ResultCode.SUCCESS.getMessage());
        result.setData(data);
        return result;
    }

    public static <T> GlobalResult<T> success(String message, T data) {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(ResultCode.SUCCESS.getCode());
        result.setMessage(message);
        result.setData(data);
        return result;
    }

    public static <T> GlobalResult<T> fail() {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(ResultCode.FAIL.getCode());
        result.setMessage(ResultCode.FAIL.getMessage());
        return result;
    }

    public static <T> GlobalResult<T> fail(String message) {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(ResultCode.FAIL.getCode());
        result.setMessage(message);
        return result;
    }

    public static <T> GlobalResult<T> fail(int code, String message) {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    public static <T> GlobalResult<T> fail(ResultCode resultCode) {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(resultCode.getCode());
        result.setMessage(resultCode.getMessage());
        return result;
    }

    public static <T> GlobalResult<T> fail(ResultCode resultCode, String message) {
        GlobalResult<T> result = new GlobalResult<>();
        result.setCode(resultCode.getCode());
        result.setMessage(message);
        return result;
    }

    public static <T> GlobalResult<T> status(boolean success) {
        return success ? success() : fail();
    }
}
