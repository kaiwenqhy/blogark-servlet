package com.youlinaixu.blogark.service;

import com.youlinaixu.blogark.dao.UserDao;
import com.youlinaixu.blogark.util.PasswordUtils;

import java.sql.SQLException;

public class RegisterService {
    private final UserDao userDao = new UserDao();

    private final String USERNAME_PATTERN = "^\\w{3,16}$";
    private final String PASSWORD_PATTERN = "^[A-Za-z0-9!@#$%^&*()_+\\-=\\[\\]{};:',.<>/?]{6,20}$";
    private final String EMAIL_PATTERN = "^[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.com$";

    public int register(String username, String password, String email) throws SQLException {

        username = (username == null ? "" : username.trim());
        email = (email == null ? "" : email.trim());

        if (!username.matches(USERNAME_PATTERN)) {
            throw new IllegalArgumentException("用户名格式错误，应为3-16个字母、数字或下划线");
        }
        if (!password.matches(PASSWORD_PATTERN)) {
            throw new IllegalArgumentException("密码需为 6-20 位，只能包含字母、数字，以及常见符号");
        }
        if (!email.matches(EMAIL_PATTERN)) {
            throw new IllegalArgumentException("邮箱格式错误，例如 student@example.com");
        }

        if (userDao.existsByUsername(username)) {
            throw new IllegalArgumentException("用户名已被存在");
        }
        if (userDao.existsByEmail(email)) {
            throw new IllegalArgumentException("邮箱已被存在");
        }

        // 入库前做 BCrypt 哈希，数据库里不保存明文密码
        String hashedPassword = PasswordUtils.encryptPassword(password);
        return userDao.insertUser(username, hashedPassword, email);
    }
}
