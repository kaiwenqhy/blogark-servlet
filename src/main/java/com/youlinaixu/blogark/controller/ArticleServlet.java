package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.dao.ArticleDao;
import com.youlinaixu.blogark.entity.Article;
import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/api/articles")
public class ArticleServlet extends HttpServlet {
    private final ArticleDao articleDao = new ArticleDao();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        try{
            List<Article> articles = articleDao.findAllArticles();
            JsonUtils.write(response, 200, Result.ok(articles));
        }catch(Exception e){
            e.printStackTrace();
            JsonUtils.write(response, 500, Result.fail(500, "获取文章失败" ));
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}