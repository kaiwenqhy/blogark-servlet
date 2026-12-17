package com.youlinaixu.blogark.util;

import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

public class DruidUtils {

    private static final DataSource DATA_SOURCE = createDataSource();

    private DruidUtils() {
    }

    private static DataSource createDataSource() {
        Properties pro = new Properties();

        try (InputStream in = DruidUtils.class.getClassLoader().getResourceAsStream("druid.properties")) {
            if (in == null) {
                throw new IllegalStateException("classpath 中找不到 druid.properties，请确认它位于 src/main/resources 下");
            }
            pro.load(in);
        } catch (Exception e) {
            throw new ExceptionInInitializerError("加载 druid.properties 失败：" + e.getMessage());
        }

        try {
            return DruidDataSourceFactory.createDataSource(pro);
        } catch (Exception e) {
            throw new ExceptionInInitializerError("创建 Druid 数据源失败：" + e.getMessage());
        }
    }

    public static Connection getConnection() throws SQLException {
        return DATA_SOURCE.getConnection();
    }

    public static void shutdown() throws SQLException {
        ((DruidDataSource) DATA_SOURCE).close();
    }
}
