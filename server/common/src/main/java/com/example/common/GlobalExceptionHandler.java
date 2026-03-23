package com.example.common;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public GlobalResult<Void> handleBusinessException(BusinessException e, HttpServletRequest request) {
        log.warn("Business exception at {}: {}", request.getRequestURI(), e.getMessage());
        return GlobalResult.fail(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public GlobalResult<Void> handleValidationException(MethodArgumentNotValidException e, HttpServletRequest request) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        log.warn("Validation failed at {}: {}", request.getRequestURI(), message);
        return GlobalResult.fail(ResultCode.VALIDATE_FAILED, message);
    }

    @ExceptionHandler(BindException.class)
    public GlobalResult<Void> handleBindException(BindException e, HttpServletRequest request) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));
        log.warn("Bind exception at {}: {}", request.getRequestURI(), message);
        return GlobalResult.fail(ResultCode.VALIDATE_FAILED, message);
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public GlobalResult<Void> handleMissingParameterException(MissingServletRequestParameterException e, HttpServletRequest request) {
        String message = "缺少必需参数: " + e.getParameterName();
        log.warn("Missing parameter at {}: {}", request.getRequestURI(), message);
        return GlobalResult.fail(ResultCode.VALIDATE_FAILED, message);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public GlobalResult<Void> handleTypeMismatchException(MethodArgumentTypeMismatchException e, HttpServletRequest request) {
        String message = "参数类型不匹配: " + e.getName();
        log.warn("Type mismatch at {}: {}", request.getRequestURI(), message);
        return GlobalResult.fail(ResultCode.VALIDATE_FAILED, message);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public GlobalResult<Void> handleMethodNotSupportedException(HttpRequestMethodNotSupportedException e, HttpServletRequest request) {
        String message = "不支持的请求方法: " + e.getMethod();
        log.warn("Method not supported at {}: {}", request.getRequestURI(), message);
        return GlobalResult.fail(ResultCode.VALIDATE_FAILED, message);
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    public GlobalResult<Void> handleNoHandlerFoundException(NoHandlerFoundException e, HttpServletRequest request) {
        log.warn("No handler found at {}: {}", request.getRequestURI(), e.getMessage());
        return GlobalResult.fail(ResultCode.NOT_FOUND, "资源不存在");
    }

    @ExceptionHandler(Exception.class)
    public GlobalResult<Void> handleException(Exception e, HttpServletRequest request) {
        log.error("Internal server error at {}: {}", request.getRequestURI(), e.getMessage(), e);
        return GlobalResult.fail(ResultCode.INTERNAL_SERVER_ERROR, "服务器内部错误");
    }
}
