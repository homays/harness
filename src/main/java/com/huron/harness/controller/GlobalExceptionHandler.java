package com.huron.harness.controller;

import com.huron.harness.domain.dto.ApiResult;
import com.huron.harness.domain.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResult<Void> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult().getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .collect(Collectors.joining("; "));
        log.warn("参数校验失败: {}", message);
        return ApiResult.error(400, message);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ApiResult<Void> handleNotFound(ResourceNotFoundException ex) {
        log.warn("资源不存在: {}", ex.getMessage());
        return ApiResult.error(404, ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ApiResult<Void> handleGeneral(Exception ex) {
        log.error("未预期异常", ex);
        return ApiResult.error(500, "内部服务器错误");
    }
}