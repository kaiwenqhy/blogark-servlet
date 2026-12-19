package com.youlinaixu.blogark.entity;

public class Article {
    private int id;
    /**
     * 文章标题
     */
    private String title;
    /**
     * 文章内容
     */
    private String content;

    /**
     * 注意这里是 String 而不是 LocalDateTime。
     * 原因：Jackson 默认不认识 java.time 类型，直接序列化 LocalDateTime 会抛
     * InvalidDefinitionException。改成 String 后由 DAO 负责格式化，前端拿到就能直接显示，
     * 也不需要额外引入 jackson-datatype-jsr310 模块。
     */
    private String createTime;

    /**
     * 文章作者 ID
     */
    private int userId;
    /**
     * 文章作者用户名
     */
    private String author;

    public Article() {
    }

    public Article(int id, String title, String content, String createTime, int userId, String author) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.createTime = createTime;
        this.userId = userId;
        this.author = author;
    }

    //getter and setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", createTime=" + createTime +
                ", userId=" + userId +
                ", author='" + author + '\'' +
                '}';
    }
}