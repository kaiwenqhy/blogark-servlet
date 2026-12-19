package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.dao.ArticleDao;
import com.youlinaixu.blogark.entity.Article;
import com.youlinaixu.blogark.entity.PageResult;
import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.service.ArticleService;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/api/articles")
public class ArticleServlet extends HttpServlet {
    private final ArticleService articleService = new ArticleService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try{
            int page = parseInt(request.getParameter("page"), 1);
            int size = parseInt(request.getParameter("size"), 5);

            PageResult<Article> pageResult = articleService.getPage(page, size);
            JsonUtils.write(response, 200, Result.ok(pageResult));
        }catch(Exception e){
            e.printStackTrace();
            JsonUtils.write(response, 500, Result.fail(500, "获取文章失败"));
        }


    }

    /** 参数缺失或非法时返回默认值，避免 NumberFormatException 直接 500 */
    private int parseInt(String raw, int defaultValue) {
        if (raw == null || raw.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(raw.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        JsonUtils.write(response, 405, Result.fail(405, "请使用 GET 请求获取文章列表"));
    }
}