-- ============================================================
-- blogArk 个人博客 · 数据库初始化脚本
-- 适用：MySQL 8.0+
-- 用法：mysql -uroot -p < sql/schema.sql
-- 说明：脚本可重复执行；若库中已有表，请先看文件末尾的"升级说明"
-- ============================================================

CREATE DATABASE IF NOT EXISTS `blogark`
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE `blogark`;

CREATE TABLE IF NOT EXISTS `user` (
                                      `id`       INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
                                      `username` VARCHAR(20)  NOT NULL                COMMENT '用户名',
    `password` VARCHAR(60)  NOT NULL                COMMENT '密码（当前为明文，后续改为 BCrypt）',
    `email`    VARCHAR(100) NOT NULL                COMMENT '邮箱',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_user_username` (`username`),
    UNIQUE KEY `uk_user_email` (`email`)
    ) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户表';

CREATE TABLE IF NOT EXISTS `article` (
                                         `id`          INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
                                         `title`       VARCHAR(100) NOT NULL                COMMENT '标题',
    `content`     TEXT         NOT NULL                COMMENT '正文',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `user_id`     INT          NOT NULL                COMMENT '作者 ID',
    PRIMARY KEY (`id`),
    KEY `idx_article_user_id`     (`user_id`),
    KEY `idx_article_create_time` (`create_time`),
    CONSTRAINT `fk_article_user_id` FOREIGN KEY (`user_id`) REFERENCES `user` (`id`)
    ) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '文章表';

-- ---------------- 演示数据 ----------------
INSERT IGNORE INTO `user` (`id`, `username`, `password`, `email`) VALUES
                                                                      (1, 'admin',    '123456', 'admin@example.com'),
                                                                      (2, 'zhangsan', '123456', 'zhangsan@example.com');

INSERT IGNORE INTO `article` (`id`, `title`, `content`, `user_id`) VALUES
                                                                       (1, '第一篇博客',     '这是我用 Servlet + JDBC 写成的第一个博客系统。', 1),
                                                                       (2, '关于分层的思考', 'Controller 只负责收发参数，Service 负责业务规则，DAO 只负责 SQL。', 2);

-- ============================================================
-- 升级说明（库已存在时按需执行，不要重复跑）
-- 原 email 字段只有 VARCHAR(20)，稍长的邮箱会触发 Data too long
-- ============================================================
-- ALTER TABLE `user` MODIFY `email`    VARCHAR(100) NOT NULL;
ALTER TABLE `user` MODIFY `password` VARCHAR(60)  NOT NULL;

UPDATE `user`
SET password = '$2a$10$UFVNYMzMVUzK7mANplAg6.7KjWPLHYu7NVsPgFopN7uYAEd0MP9dq'
WHERE username = 'youlinaixu';
