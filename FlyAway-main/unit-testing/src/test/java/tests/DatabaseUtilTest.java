package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import util.DatabaseUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseUtilTest {

    @Test(description = "Test database connection creation")
    public void testGetConnection() {
        try {
            // Act
            Connection connection = DatabaseUtil.getConnection();
            
            // Assert
            Assert.assertNotNull(connection, "Connection should not be null");
            Assert.assertFalse(connection.isClosed(), "Connection should be open");
            
            // Cleanup
            connection.close();
        } catch (SQLException e) {
            // This test will fail if database is not running
            // In a real scenario, you would use a test database or mock
            Assert.fail("Database connection failed: " + e.getMessage());
        }
    }

    @Test(description = "Test database connection properties")
    public void testConnectionProperties() {
        try {
            // Act
            Connection connection = DatabaseUtil.getConnection();
            
            // Assert
            Assert.assertNotNull(connection.getMetaData(), "Connection metadata should not be null");
            Assert.assertFalse(connection.getAutoCommit(), "Auto-commit should be false");
            
            // Cleanup
            connection.close();
        } catch (SQLException e) {
            Assert.fail("Database connection failed: " + e.getMessage());
        }
    }

    @Test(description = "Test closeResources with null values")
    public void testCloseResourcesWithNullValues() {
        // Act & Assert - Should not throw exception
        try {
            DatabaseUtil.closeResources(null, null, null);
            Assert.assertTrue(true, "closeResources should handle null values gracefully");
        } catch (Exception e) {
            Assert.fail("closeResources should not throw exception with null values: " + e.getMessage());
        }
    }

    @Test(description = "Test closeResources with valid resources")
    public void testCloseResourcesWithValidResources() {
        try {
            // Arrange
            Connection connection = DatabaseUtil.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT 1");
            
            // Act
            DatabaseUtil.closeResources(connection, statement, resultSet);
            
            // Assert
            Assert.assertTrue(connection.isClosed(), "Connection should be closed");
            Assert.assertTrue(statement.isClosed(), "Statement should be closed");
            Assert.assertTrue(resultSet.isClosed(), "ResultSet should be closed");
            
        } catch (SQLException e) {
            Assert.fail("Database operation failed: " + e.getMessage());
        }
    }

    @Test(description = "Test multiple connection creation")
    public void testMultipleConnections() {
        try {
            // Act
            Connection connection1 = DatabaseUtil.getConnection();
            Connection connection2 = DatabaseUtil.getConnection();
            
            // Assert
            Assert.assertNotNull(connection1, "First connection should not be null");
            Assert.assertNotNull(connection2, "Second connection should not be null");
            Assert.assertNotSame(connection1, connection2, "Connections should be different instances");
            
            // Cleanup
            connection1.close();
            connection2.close();
        } catch (SQLException e) {
            Assert.fail("Multiple connections failed: " + e.getMessage());
        }
    }

    @Test(description = "Test connection after closing")
    public void testConnectionAfterClosing() {
        try {
            // Arrange
            Connection connection = DatabaseUtil.getConnection();
            connection.close();
            
            // Assert
            Assert.assertTrue(connection.isClosed(), "Connection should be closed");
            
        } catch (SQLException e) {
            Assert.fail("Connection test failed: " + e.getMessage());
        }
    }

    @Test(description = "Test database URL format")
    public void testDatabaseUrlFormat() {
        // This test verifies the expected database URL format
        // In a real scenario, you might want to make the URL configurable
        String expectedUrlPattern = "jdbc:mysql://localhost:3306/flyaway";
        
        // Since the URL is hardcoded in the class, we can't directly test it
        // But we can verify the connection works with the expected format
        try {
            Connection connection = DatabaseUtil.getConnection();
            String actualUrl = connection.getMetaData().getURL();
            Assert.assertTrue(actualUrl.contains("flyaway"), "Database URL should contain flyaway database name");
            connection.close();
        } catch (SQLException e) {
            Assert.fail("Database URL test failed: " + e.getMessage());
        }
    }

    @Test(description = "Test database driver loading")
    public void testDatabaseDriverLoading() {
        try {
            // Act
            Connection connection = DatabaseUtil.getConnection();
            String driverName = connection.getMetaData().getDriverName();
            
            // Assert
            Assert.assertNotNull(driverName, "Driver name should not be null");
            Assert.assertTrue(driverName.toLowerCase().contains("mysql"), "Driver should be MySQL driver");
            
            // Cleanup
            connection.close();
        } catch (SQLException e) {
            Assert.fail("Database driver test failed: " + e.getMessage());
        }
    }

    @Test(description = "Test database version")
    public void testDatabaseVersion() {
        try {
            // Act
            Connection connection = DatabaseUtil.getConnection();
            String version = connection.getMetaData().getDatabaseProductVersion();
            
            // Assert
            Assert.assertNotNull(version, "Database version should not be null");
            Assert.assertFalse(version.isEmpty(), "Database version should not be empty");
            
            // Cleanup
            connection.close();
        } catch (SQLException e) {
            Assert.fail("Database version test failed: " + e.getMessage());
        }
    }

    @Test(description = "Test connection timeout")
    public void testConnectionTimeout() {
        try {
            // Act
            Connection connection = DatabaseUtil.getConnection();
            int timeout = connection.getNetworkTimeout();
            
            // Assert
            // Note: Default timeout might be 0 or a specific value depending on MySQL configuration
            Assert.assertTrue(timeout >= 0, "Network timeout should be non-negative");
            
            // Cleanup
            connection.close();
        } catch (SQLException e) {
            Assert.fail("Connection timeout test failed: " + e.getMessage());
        }
    }
} 