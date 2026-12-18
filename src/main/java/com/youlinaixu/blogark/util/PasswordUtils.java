package com.youlinaixu.blogark.util;

import org.mindrot.jbcrypt.BCrypt;

public class PasswordUtils {

    /**
     * 密码加密盐值轮数(成本因子)cost = 10
     */
    private static final int SALT_ROUNDS = 10;

    private PasswordUtils(){}

    /** 生成哈希 */
    public static String encryptPassword(String password) {
        if(password == null || password.isEmpty()){
            throw new IllegalArgumentException("密码不能为空");
        }
        return BCrypt.hashpw(password, BCrypt.gensalt(SALT_ROUNDS));
    }

    /** 校验密码 */
    public static boolean checkPassword(String password, String hashedPassword) {
        if(password == null || password.isEmpty()||hashedPassword == null || hashedPassword.isEmpty()){
            return false;
        }
        try{
            return BCrypt.checkpw(password, hashedPassword);
        }catch (Exception e){
            return false;
        }
    }
}
