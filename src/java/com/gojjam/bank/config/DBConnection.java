package com.gojjam.bank.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection {

    private static final Logger LOGGER = Logger.getLogger(DBConnection.class.getName());
    private static final String HOST     = setting("DB_HOST", "localhost");
    private static final String PORT     = setting("DB_PORT", "3306");
    private static final String DATABASE = setting("DB_NAME", "gojjam_bank");
    private static final String USER     = setting("DB_USER", "root");
    private static final String PASSWORD = setting("DB_PASSWORD", "");
    private static final String URL =
            "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
            + "?useSSL=false"
            + "&serverTimezone=Africa/Addis_Ababa"
            + "&allowPublicKeyRetrieval=true"
            + "&useUnicode=true"
            + "&characterEncoding=UTF-8"
            + "&autoReconnect=true";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            LOGGER.info("MySQL JDBC Driver loaded successfully.");
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "MySQL JDBC Driver not found!", e);
            throw new ExceptionInInitializerError("MySQL JDBC Driver missing from classpath.");
        }
    }

    /** Returns a fresh JDBC connection. Caller MUST close it (use try-with-resources). */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String setting(String name, String fallback) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? fallback : value;
    }

    private DBConnection() { /* utility class – no instances */ }
}