package com.youlinaixu.blogark.dao;

import com.mysql.cj.protocol.Resultset;
import com.youlinaixu.blogark.entity.Article;
import com.youlinaixu.blogark.util.DruidUtils;

import java.sql.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ArticleDao {


    private static final String FIND_PAGE_ARTICLES_SQL = "SELECT a.id, a.title, LEFT(a.content, 100) AS content, a.create_time, a.user_id, u.username " +
                                                        "FROM article a LEFT JOIN user u " +
                                                        "ON a.user_id = u.id ORDER BY a.create_time DESC ,a.id DESC " +
                                                        "LIMIT ? OFFSET ?";

    private static final String COUNT_ARTICLES_SQL = "SELECT COUNT(*) FROM article";

    private static final String INSERT_ARTICLE_SQL = "INSERT INTO ARTICLE (title, content, user_id) VALUES (?, ?, ?)";

    /**
     * 把数据库里的 datetime 格式化成前端直接能显示的字符串。
     */
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");


    /**
     * 统计文章总数。
     *
     */
    public int countArticles() throws SQLException {
        try(Connection conn = DruidUtils.getConnection();
            PreparedStatement ps = conn.prepareStatement(COUNT_ARTICLES_SQL);
            ResultSet rs = ps.executeQuery()){
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    /**
     * 分页查询。
     *
     * @param offset 跳过多少条，等于 (page - 1) * size
     * @param size   每页多少条
     */
    public List<Article> findPageArticles(int size, int offset) throws SQLException{
        List<Article> articles = new ArrayList<>();

        try(Connection conn = DruidUtils.getConnection();
        PreparedStatement ps = conn.prepareStatement(FIND_PAGE_ARTICLES_SQL)){
            ps.setInt(1, size);
            ps.setInt(2, offset);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    articles.add(toArticle(rs));
                }
            }
        }
        return articles;
    }

    public int insert(Article article) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_ARTICLE_SQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, article.getTitle());
            ps.setString(2, article.getContent());
            ps.setInt(3, article.getUserId());

            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new SQLException("发布失败：影响行数为 0");
            }

            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : 0;
            }
        }
    }




    private Article toArticle(ResultSet rs) throws SQLException {
        Article article = new Article();
        article.setId(rs.getInt("id"));
        article.setTitle(rs.getString("title"));
        article.setContent(rs.getString("content"));

        // create_time 可能为 null，先取出来判空再格式化，避免 NullPointerException
        Timestamp createTime = rs.getTimestamp("create_time");
        article.setCreateTime(createTime == null ? "" : createTime.toLocalDateTime().format(TIME_FORMAT));
        article.setUserId(rs.getInt("user_id"));
        article.setAuthor(rs.getString("username"));
        return article;
    }
}