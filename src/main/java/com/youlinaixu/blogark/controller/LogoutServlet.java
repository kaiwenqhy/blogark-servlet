package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/api/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        JsonUtils.write(response, 405, Result.fail(405, "退出登录请使用 POST 提交"));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();

        if(session != null){
            session.invalidate();
        }

        //返回成功结果
        JsonUtils.write(response, 200, Result.ok("退出登录成功"));
    }
}