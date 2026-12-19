package com.youlinaixu.blogark.controller;

import com.youlinaixu.blogark.entity.Result;
import com.youlinaixu.blogark.entity.User;
import com.youlinaixu.blogark.service.ArticleService;
import com.youlinaixu.blogark.util.JsonUtils;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/new-article")
public class NewArticleServlet extends HttpServlet {

    private final ArticleService articleService = new ArticleService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");



        // 作者身份只能从 Session 取出来
        HttpSession session = request.getSession(false);          // false：没有就返回 null
        User loginUser = (session == null ? null : (User) session.getAttribute("userInfo"));

        if (loginUser == null) {
            JsonUtils.write(response, 401, Result.fail(401, "未登录，请先登录"));
            return;
        }

        //取参数（JSON 和表单都兼容）
        String title;
        String content;

        if (JsonUtils.isJsonRequest(request)) {
            Map<String, Object> body = JsonUtils.jsonToMap(request);
            title = JsonUtils.getString(body, "title");
            content = JsonUtils.getString(body, "content");
        } else {
            title = request.getParameter("title");
            content = request.getParameter("content");
        }

        //交给 Service，再交给 DAO
        try {
            int newId = articleService.publish(loginUser.getId(), title, content);

            Map<String, Object> data = new HashMap<>();
            data.put("id", newId);
            JsonUtils.write(response, 200, Result.ok(data));
        } catch (IllegalArgumentException e) {
            JsonUtils.write(response, 400, Result.fail(400, e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            JsonUtils.write(response, 500, Result.fail(500, "发布失败：" + e.getMessage()));
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        JsonUtils.write(response, 405, Result.fail(405, "发布文章请使用 POST 提交"));
    }
}