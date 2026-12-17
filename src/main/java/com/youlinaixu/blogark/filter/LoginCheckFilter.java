package com.youlinaixu.blogark.filter;

import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

public class LoginCheckFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        //强转为 HttpServletRequest 和 HttpServletResponse 类
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        //获取服务器里的session，没有就返回null
        HttpSession session = req.getSession(false);

        Object user = (session == null) ? null : session.getAttribute("userInfo");

        // 检查用户是否登录
        if (user == null) {
            JsonUtils.write(resp, 401, Result.fail(401, "请先登录"));
            return;
        }
        //登录则放行
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
    }
}