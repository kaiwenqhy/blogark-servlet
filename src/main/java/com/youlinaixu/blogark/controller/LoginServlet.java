package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.entity.User;
import com.youlinaixu.blogark.service.LoginProcess;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        JsonUtils.write(response, 405, Result.fail(405, "方法不存在(请用POST方法)"));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        LoginProcess loginProcess = new LoginProcess();

        String username;
        String password;

        // 检查请求是否为 JSON 格式
        if (JsonUtils.isJsonRequest(request)) {
            // 从 JSON体中提取 username 和 password
            Map<String,Object> map = JsonUtils.jsonToMap(request);
            username = JsonUtils.getString(map, "username");
            password = JsonUtils.getString(map, "password");
        }
        else{
            // 从表单参数中提取 username 和 password
            username = request.getParameter("username");
            password = request.getParameter("password");
        }

        try{
            // 交给登录服务层登录处理
            User user = loginProcess.login(username, password);

            HttpSession session = request.getSession(true);
            session.setAttribute("userInfo", user);

            Map<String, Object> data = new HashMap<>();
            // 登录成功，返回用户信息便于显示
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("email", user.getEmail());
            JsonUtils.write(response, 200, Result.ok(data));
        }
        // 登录失败，返回错误信息
        catch (IllegalArgumentException e){
            JsonUtils.write(response, 400, Result.fail(400, e.getMessage()));
        }
        // 其他错误，返回服务器异常信息
        catch (Exception e){
            JsonUtils.write(response, 500, Result.fail(500, "服务器异常"));
        }
    }
}