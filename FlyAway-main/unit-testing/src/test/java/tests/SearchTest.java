package tests;

import model.Search;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchTest {

    @BeforeMethod
    public void setUp() {
        // Reset static variables before each test
        Search.date = null;
        Search.day = null;
        Search.source = null;
        Search.destination = null;
        Search.persons = 0;
    }

    @Test(description = "Test getQuery method with valid data")
    public void testGetQueryWithValidData() {
        // Arrange
        Search.date = "2024-07-01";
        Search.day = "MONDAY";
        Search.source = "India";
        Search.destination = "USA";
        Search.persons = 2;

        // Act
        String query = Search.getQuery();

        // Assert
        String expectedQuery = "SELECT * FROM flight WHERE source = 'India' AND destination='USA' AND days like '%MONDAY%'";
        Assert.assertEquals(query, expectedQuery, "Query should match expected format");
    }

    @Test(description = "Test getQuery method with null values")
    public void testGetQueryWithNullValues() {
        // Arrange
        Search.date = null;
        Search.day = null;
        Search.source = null;
        Search.destination = null;
        Search.persons = 0;

        // Act
        String query = Search.getQuery();

        // Assert
        String expectedQuery = "SELECT * FROM flight WHERE source = 'null' AND destination='null' AND days like '%null%'";
        Assert.assertEquals(query, expectedQuery, "Query should handle null values");
    }

    @Test(description = "Test getQuery method with empty strings")
    public void testGetQueryWithEmptyStrings() {
        // Arrange
        Search.date = "";
        Search.day = "";
        Search.source = "";
        Search.destination = "";
        Search.persons = 1;

        // Act
        String query = Search.getQuery();

        // Assert
        String expectedQuery = "SELECT * FROM flight WHERE source = '' AND destination='' AND days like '%'";
        Assert.assertEquals(query, expectedQuery, "Query should handle empty strings");
    }

    @Test(description = "Test getQuery method with special characters")
    public void testGetQueryWithSpecialCharacters() {
        // Arrange
        Search.date = "2024-07-01";
        Search.day = "MONDAY, TUESDAY";
        Search.source = "New York";
        Search.destination = "Los Angeles";
        Search.persons = 3;

        // Act
        String query = Search.getQuery();

        // Assert
        String expectedQuery = "SELECT * FROM flight WHERE source = 'New York' AND destination='Los Angeles' AND days like '%MONDAY, TUESDAY%'";
        Assert.assertEquals(query, expectedQuery, "Query should handle special characters and spaces");
    }

    @Test(description = "Test getQuery method with different day formats")
    public void testGetQueryWithDifferentDayFormats() {
        // Arrange
        Search.date = "2024-07-01";
        Search.day = "FRIDAY";
        Search.source = "UK";
        Search.destination = "India";
        Search.persons = 1;

        // Act
        String query = Search.getQuery();

        // Assert
        String expectedQuery = "SELECT * FROM flight WHERE source = 'UK' AND destination='India' AND days like '%FRIDAY%'";
        Assert.assertEquals(query, expectedQuery, "Query should work with different day formats");
    }

    @Test(description = "Test static variable assignments")
    public void testStaticVariableAssignments() {
        // Arrange & Act
        Search.date = "2024-07-01";
        Search.day = "WEDNESDAY";
        Search.source = "USA";
        Search.destination = "UK";
        Search.persons = 4;

        // Assert
        Assert.assertEquals(Search.date, "2024-07-01", "Date should be set correctly");
        Assert.assertEquals(Search.day, "WEDNESDAY", "Day should be set correctly");
        Assert.assertEquals(Search.source, "USA", "Source should be set correctly");
        Assert.assertEquals(Search.destination, "UK", "Destination should be set correctly");
        Assert.assertEquals(Search.persons, 4, "Persons should be set correctly");
    }

    @Test(description = "Test query contains all required SQL components")
    public void testQueryContainsRequiredComponents() {
        // Arrange
        Search.date = "2024-07-01";
        Search.day = "MONDAY";
        Search.source = "India";
        Search.destination = "USA";
        Search.persons = 2;

        // Act
        String query = Search.getQuery();

        // Assert
        Assert.assertTrue(query.contains("SELECT * FROM flight"), "Query should contain SELECT statement");
        Assert.assertTrue(query.contains("WHERE"), "Query should contain WHERE clause");
        Assert.assertTrue(query.contains("source ="), "Query should contain source condition");
        Assert.assertTrue(query.contains("destination="), "Query should contain destination condition");
        Assert.assertTrue(query.contains("days like"), "Query should contain days condition");
    }
} 