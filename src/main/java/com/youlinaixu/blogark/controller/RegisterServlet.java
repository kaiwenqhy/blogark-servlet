package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.entity.User;
import com.youlinaixu.blogark.service.RegisterService;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/register")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        RegisterService registerService = new RegisterService();

        String username;
        String password;
        String email;

        // 解析请求体,获取参数
        //

        //判断请求体是否为json格式
        if(JsonUtils.isJsonRequest(request)){
            Map<String, Object> map = JsonUtils.jsonToMap(request);
            username = JsonUtils.getString(map, "username");
            password = JsonUtils.getString(map, "password");
            email = JsonUtils.getString(map, "email");
        }else{
            username = request.getParameter("username");
            password = request.getParameter("password");
            email = request.getParameter("email");
        }

        try{
            int userId = registerService.register(username, password, email);

            Map<String, Object> data = new HashMap<>();
            data.put("id", userId);
            data.put("username", username);
            data.put("email", email);
            JsonUtils.write(response, 200, Result.ok(data));

        }catch(IllegalArgumentException e){
            JsonUtils.write(response, 400, Result.fail(400, e.getMessage()));
        }
        catch (Exception e) {
            e.printStackTrace();
            JsonUtils.write(response, 500, Result.fail(500, "注册失败，请稍后重试"));
        }
    }
}