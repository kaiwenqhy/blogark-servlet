package com.youlinaixu.blogark.entity;

/**
 * code：200 成功 / 400 参数错误 / 401 未登录 / 405 方法不存在 / 500 服务器异常
 */
public class Result<T>  {
    /**
     * 状态码
     */
    private int code;
    /**
     * 状态描述
     */
    private String msg;
    /**
     * 响应数据
     */
    private Object data;

    public Result() {
    }

    public Result(int code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    // 成功响应
    public static Result ok() {
        return new Result(200, "ok", null);
    }

    // 成功响应，包含数据
    public static Result ok(Object data) {
        return new Result(200, "ok", data);
    }

    // 失败响应
    public static Result fail(int code, String msg) {
        return new Result(code, msg, null);
    }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }

    public Object getData() { return data; }
    public void setData(Object data) { this.data = data; }
}