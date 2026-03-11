package com.example.usedcar.common;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 */
@RestControllerAdvice  // 全局捕获Controller层异常
public class GlobalExceptionHandler {

    // 捕获所有异常
    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        System.out.println("进入全局异常处理!");
        e.printStackTrace();  // 打印异常栈（开发环境）
        return Result.error("系统异常：" + e.getMessage());
    }
}