package tsiupackages.bankmanagementsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnector {
    private final String URL = "jdbc:mysql://localhost:3306/bankmanagementsystem";
    private final String USER;
    private final String PASS;
    private Connection conn;
    private PreparedStatement pstmt;
    private ResultSet rs;

    public DatabaseConnector(String user, String pass) {
        this.USER = user;
        this.PASS = pass;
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