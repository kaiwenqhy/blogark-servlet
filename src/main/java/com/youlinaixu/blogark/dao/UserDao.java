package com.youlinaixu.blogark.dao;

import com.youlinaixu.blogark.entity.User;
import com.youlinaixu.blogark.util.DruidUtils;

import java.sql.*;

public class UserDao {

    public UserDao(){};

    //数据库操作
    //private static final String FIND_BY_USERNAME_AND_PASSWORD_SQL = "SELECT * FROM user WHERE username = ? AND password = ?";
    private static final String INSERT_USER_SQL = "INSERT INTO user (username, password, email) VALUES (?, ?, ?)";
    private static final String EXISTS_USERNAME_SQL = "SELECT 1 FROM `user` WHERE username = ? LIMIT 1";
    private static final String EXISTS_EMAIL_SQL = "SELECT 1 FROM `user` WHERE email = ? LIMIT 1";
    private static final String FIND_BY_USERNAME = "SELECT * FROM `user` WHERE username = ? LIMIT 1";
    /** 用户名是否已被占用 */
    public boolean existsByUsername(String username) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(EXISTS_USERNAME_SQL)) {

            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();          // 有字段则存在
            }
        }
    }

    /** 邮箱是否已被占用 */
    public boolean existsByEmail(String email) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(EXISTS_EMAIL_SQL)) {

            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

//    public User findByNameAndPass(String username, String password) throws SQLException {
//        try(Connection conn = DruidUtils.getConnection()){
//            PreparedStatement prestat = conn.prepareStatement(FIND_BY_USERNAME_AND_PASSWORD_SQL);
//            prestat.setString(1,username);
//            prestat.setString(2,password);
//
//            try(ResultSet rs = prestat.executeQuery()){
//                return rs.next() ? toUser(rs) : null;
//            }
//        }
//    }

    /** 按用户名查询用户，查不到返回 null */
    public User findByUsername(String username) throws SQLException {
        try (Connection conn = DruidUtils.getConnection();
             PreparedStatement prestat = conn.prepareStatement(FIND_BY_USERNAME)) {
            prestat.setString(1, username);
            try (ResultSet rs = prestat.executeQuery()) {
                return rs.next() ? toUser(rs) : null;
            }
        }
    }

    /** 插入用户 */
    public int insertUser(String username, String password, String email) throws SQLException {
        try (Connection conn = DruidUtils.getConnection()) {
            PreparedStatement prestat = conn.prepareStatement(INSERT_USER_SQL, Statement.RETURN_GENERATED_KEYS);
            prestat.setString(1, username);
            prestat.setString(2, password);
            prestat.setString(3, email);
            int rows = prestat.executeUpdate();
            if (rows == 0) {
                throw new SQLException("插入用户失败：影响行数为 0");
            }

            try (ResultSet keys = prestat.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : 0;
            }
        }
    }

    private User toUser(ResultSet rs) throws SQLException {
        User user = new User();
        user.setId(rs.getInt("id"));
        user.setUsername(rs.getString("username"));
        user.setPassword(rs.getString("password"));
        user.setEmail(rs.getString("email"));
        return user;
    }
}
