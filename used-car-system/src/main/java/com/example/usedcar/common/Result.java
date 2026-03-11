package com.example.usedcar.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一返回结果封装
 */
@Data
// 新增：生成全参的public构造方法（关键！）
@AllArgsConstructor
// 可选：生成无参构造方法（避免其他场景报错）
@NoArgsConstructor
public class Result<T> {
    // 状态码：200成功 500失败
    private Integer code;
    // 返回信息
    private String msg;
    // 返回数据
    private T data;

    // 成功（无数据）
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    // 成功（有数据）
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    // 失败
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }
}