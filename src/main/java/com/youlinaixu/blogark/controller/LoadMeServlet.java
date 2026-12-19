package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.entity.User;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/me")
public class LoadMeServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if(session == null) {
            JsonUtils.write(response, 500, Result.fail(500, "服务器异常，请重新登录"));
            return;
        }

        User user = (User) session.getAttribute("userInfo");
        if(user == null){
            JsonUtils.write(response, 401, Result.fail(401, "未登录"));
            return;
        }

        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("email", user.getEmail());

        JsonUtils.write(response, 200, Result.ok(data));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}