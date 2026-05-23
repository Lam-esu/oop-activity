package com.secureapp.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public final class Database {
    private static HikariDataSource dataSource;

    private Database() {}

    public static synchronized DataSource getDataSource() {
        if (dataSource == null) {
            String host = AppConfig.get("DB_HOST");
            String port = AppConfig.get("DB_PORT");
            String dbName = AppConfig.get("DB_NAME");
            String user = AppConfig.get("DB_USER");
            String password = AppConfig.get("DB_PASSWORD");

            String jdbcUrl = "jdbc:mysql://" + host + ":" + port + "/" + dbName
                    + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(jdbcUrl);
            config.setUsername(user);
            config.setPassword(password);
            config.setMaximumPoolSize(10);
            config.setMinimumIdle(2);
            config.setPoolName("SecureRecordsPool");

            dataSource = new HikariDataSource(config);
        }

        return dataSource;
    }

    public static Connection getConnection() throws SQLException {
        return getDataSource().getConnection();
    }
}
