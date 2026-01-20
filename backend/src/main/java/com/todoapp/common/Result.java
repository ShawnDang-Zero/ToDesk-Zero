package com.todoapp.common;

import lombok.Data;

/**
 * 统一响应结果类
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */
@Data
public class Result<T> {
    
    /**
     * 响应码
     */
    private Integer code;
    
    /**
     * 响应消息
     */
    private String message;
    
    /**
     * 响应数据
     */
    private T data;
    
    /**
     * 时间戳
     */
    private Long timestamp;
    
    /**
     * 私有构造函数
     */
    private Result() {
        this.timestamp = System.currentTimeMillis();
    }
    
    /**
     * 成功响应（无数据）
     * 
     * @return 成功响应结果
     */
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.code = ResultCode.SUCCESS.getCode();
        result.message = ResultCode.SUCCESS.getMessage();
        return result;
    }
    
    /**
     * 成功响应（带数据）
     * 
     * @param data 响应数据
     * @return 成功响应结果
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = ResultCode.SUCCESS.getCode();
        result.message = ResultCode.SUCCESS.getMessage();
        result.data = data;
        return result;
    }
    
    /**
     * 成功响应（自定义消息）
     * 
     * @param message 响应消息
     * @param data 响应数据
     * @return 成功响应结果
     */
    public static <T> Result<T> success(String message, T data) {
        Result<T> result = new Result<>();
        result.code = ResultCode.SUCCESS.getCode();
        result.message = message;
        result.data = data;
        return result;
    }
    
    /**
     * 失败响应
     * 
     * @param message 错误消息
     * @return 失败响应结果
     */
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.code = ResultCode.ERROR.getCode();
        result.message = message;
        return result;
    }
    
    /**
     * 失败响应（自定义错误码）
     * 
     * @param code 错误码
     * @param message 错误消息
     * @return 失败响应结果
     */
    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.code = code;
        result.message = message;
        return result;
    }
    
    /**
     * 失败响应（使用结果码枚举）
     * 
     * @param resultCode 结果码枚举
     * @return 失败响应结果
     */
    public static <T> Result<T> error(ResultCode resultCode) {
        Result<T> result = new Result<>();
        result.code = resultCode.getCode();
        result.message = resultCode.getMessage();
        return result;
    }
    
    /**
     * 判断是否成功
     * 
     * @return true-成功，false-失败
     */
    public boolean isSuccess() {
        return ResultCode.SUCCESS.getCode().equals(this.code);
    }
    
    /**
     * 响应码枚举
     */
    public enum ResultCode {
        /**
         * 成功
         */
        SUCCESS(200, "操作成功"),
        
        /**
         * 通用错误
         */
        ERROR(500, "操作失败"),
        
        /**
         * 参数错误
         */
        PARAM_ERROR(400, "参数错误"),
        
        /**
         * 资源不存在
         */
        NOT_FOUND(404, "资源不存在"),
        
        /**
         * 未授权
         */
        UNAUTHORIZED(401, "未授权"),
        
        /**
         * 禁止访问
         */
        FORBIDDEN(403, "禁止访问");
        
        /**
         * 响应码
         */
        private final Integer code;
        
        /**
         * 响应消息
         */
        private final String message;
        
        /**
         * 构造函数
         * 
         * @param code 响应码
         * @param message 响应消息
         */
        ResultCode(Integer code, String message) {
            this.code = code;
            this.message = message;
        }
        
        /**
         * 获取响应码
         * 
         * @return 响应码
         */
        public Integer getCode() {
            return code;
        }
        
        /**
         * 获取响应消息
         * 
         * @return 响应消息
         */
        public String getMessage() {
            return message;
        }
    }
}