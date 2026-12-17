package com.youlinaixu.blogark.service;

import com.youlinaixu.blogark.dao.UserDao;
import com.youlinaixu.blogark.entity.User;

import java.sql.SQLException;

public class LoginProcess {
    private final UserDao userDao = new UserDao();

    public User login(String username, String password) throws SQLException {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("用户名不能为空");
        }
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("密码不能为空");
        }

        User user = userDao.findByNameAndPass(username, password);
        if(user == null){
            throw new IllegalArgumentException("用户名或密码错误");
        }
        return user;
    }
}
