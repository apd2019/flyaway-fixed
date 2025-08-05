package util;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {
    
    // Database configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/flyaway?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "root@123$";
    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    /**
     * Get database connection using JNDI (preferred method for Tomcat)
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Try JNDI connection first
            Context initContext = new InitialContext();
            Context envContext = (Context) initContext.lookup("java:/comp/env");
            DataSource ds = (DataSource) envContext.lookup("jdbc/flyaway");
            return ds.getConnection();
        } catch (Exception e) {
            // Fallback to direct connection
            try {
                Class.forName(DB_DRIVER);
                return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            } catch (ClassNotFoundException ex) {
                throw new SQLException("Database driver not found", ex);
            }
        }
    }
    
    /**
     * Close database resources
     */
    public static void closeResources(Connection conn, java.sql.Statement stmt, java.sql.ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
} 