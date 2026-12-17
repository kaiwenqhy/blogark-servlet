package com.youlinaixu.blogark.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Map;

public class JsonUtils {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    // 序列化为 JSON 字符串
    public static String toJson(Object obj){
        try {
            return MAPPER.writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException("JSON 序列化失败", e);
        }
    }

    // 将request体反序列化为 Map 对象
    public static Map<String, Object> jsonToMap(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        BufferedReader reader = request.getReader();
        String line;
        while((line = reader.readLine()) != null){
            sb.append(line);
        }

        return MAPPER.readValue(sb.toString(), Map.class);
    }

    // 从 Map 中获取字符串值，自动处理空值和空字符串
    public static String getString(Map map, String key){
        if(map == null || map.get(key) == null){
            return null;
        }
        return String.valueOf(map.get(key)).trim();
    }

    // 写入 JSON 响应
    public static void write(HttpServletResponse response, int status, Object body) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write(toJson(body));
    }

    // 检查请求是否为 JSON 格式
    public static boolean isJsonRequest(HttpServletRequest request) {
        String contentType = request.getContentType();
        return contentType != null && contentType.toLowerCase().contains("application/json");
    }
}
