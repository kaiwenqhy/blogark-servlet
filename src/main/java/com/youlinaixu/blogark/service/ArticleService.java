package com.youlinaixu.blogark.service;

import com.youlinaixu.blogark.dao.ArticleDao;
import com.youlinaixu.blogark.entity.Article;
import com.youlinaixu.blogark.entity.PageResult;

import java.sql.SQLException;
import java.util.List;

public class ArticleService {
    private final ArticleDao articleDao = new ArticleDao();

    private final int DEFAULT_SIZE = 5;
    private final int MAX_SIZE = 15;

    public PageResult<Article> getPage(int page, int size) throws SQLException {
        if(page < 1) {
            page = 1;
        }
        if(size < 1) {
            size = DEFAULT_SIZE;
        }
        if(size > MAX_SIZE) {
            size = MAX_SIZE;
        }

        int total = articleDao.countArticles();
        int pages = (int) Math.ceil(total / (double) size);
        int offset = (page - 1) * size;

        List<Article> articles = articleDao.findPageArticles(size, offset);
        return new PageResult<>(total, page, size, pages, articles);
    }


    /**
     * 发布文章。
     */
    public int publish(int userId, String title, String content) throws SQLException {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("标题不能为空");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("内容不能为空");
        }
        // 数据库里 title 是 VARCHAR(100)防止溢出
        if (title.trim().length() > 100) {
            throw new IllegalArgumentException("标题不能超过 100 个字符");
        }

        Article article = new Article();
        article.setTitle(title.trim());
        article.setContent(content);
        article.setUserId(userId);

        return articleDao.insert(article);
    }
}
