package com.RPG.RPGCharacher.utils;

public class Response {
    public Response(Integer code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public Integer code;
    public String message;
    public Object data;

    public static Response success(Integer code, String message, Object data) {
        return new Response(code, message, data);
    }
}
