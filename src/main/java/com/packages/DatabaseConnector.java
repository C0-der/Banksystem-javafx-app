package com.packages;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class DatabaseConnector {
    private final String URL;
    private final String USER;
    private final String PASS;
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    public DatabaseConnector() {
        Map<String, String> env = loadEnv();
        String host = env.getOrDefault("DB_HOST", "localhost");
        String port = env.getOrDefault("DB_PORT", "3306");
        String database = env.getOrDefault("DB_NAME", "bankmanagementsystem");
        this.URL = "jdbc:mysql://" + host + ":" + port + "/" + database
                + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        this.USER = env.getOrDefault("DB_USER", "root");
        this.PASS = env.getOrDefault("DB_PASSWORD", "");
    }

    private Map<String, String> loadEnv() {
        Map<String, String> values = new HashMap<>();
        Path envPath = Path.of(".env");

        if (!Files.exists(envPath)) {
            envPath = Path.of(System.getProperty("user.dir"), ".env");
        }

        try {
            if (Files.exists(envPath)) {
                for (String line : Files.readAllLines(envPath)) {
                    String trimmed = line.trim();
                    if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                        continue;
                    }
                    int separator = trimmed.indexOf('=');
                    if (separator > 0) {
                        String key = trimmed.substring(0, separator).trim();
                        String value = trimmed.substring(separator + 1).trim();
                        values.put(key, value);
                    }
                }
            }
        } catch (Exception e) {
            throw new IllegalStateException("Unable to read database configuration from .env", e);
        }

        return values;
    }

    public void openConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(URL, USER, PASS);
        }
    }

    public void closeConnection() {
        try {
            if (rs != null && !rs.isClosed()) {
                rs.close();
            }
            if (pstmt != null && !pstmt.isClosed()) {
                pstmt.close();
            }
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            System.err.println("Error closing resources: " + e.getMessage());
        }
    }

    public void setPstmt(String sql) throws SQLException {
        this.pstmt = conn.prepareStatement(sql);
    }

    public PreparedStatement getPstmt() {
        return pstmt;
    }

    public void setRs(ResultSet rs) {
        this.rs = rs;
    }

    public ResultSet getRs() {
        return rs;
    }

    public Connection getConn() {
        return conn;
    }

    public void executePstmt() throws SQLException {
        pstmt.executeUpdate();
    }

    public void display(String sql) throws SQLException {
        setPstmt(sql);
        setRs(pstmt.executeQuery());
    }

    // Transaction helpers
    public void beginTransaction() throws SQLException {
        conn.setAutoCommit(false);
    }

    public void commitTransaction() throws SQLException {
        conn.commit();
        conn.setAutoCommit(true);
    }

    public void rollbackTransaction() {
        try {
            conn.rollback();
            conn.setAutoCommit(true);
        } catch (SQLException e) {
            System.err.println("Rollback failed: " + e.getMessage());
        }
    }
}