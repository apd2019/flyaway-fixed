package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPortalPage;
import pages.SearchResultsPage;

public class FlightSearchTest extends BaseTest {

    @DataProvider(name = "validFlightSearchData")
    public Object[][] validFlightSearchData() {
        return new Object[][] {
            {"2024-07-01", "India", "USA", "2"},
            {"2024-07-01", "USA", "India", "1"},
            {"2024-07-01", "India", "UK", "3"},
            {"2024-07-01", "UK", "USA", "2"}
        };
    }

    @DataProvider(name = "invalidFlightSearchData")
    public Object[][] invalidFlightSearchData() {
        return new Object[][] {
            {"2024-07-01", "India", "India", "1"}, // Same source and destination
            {"2024-07-01", "USA", "USA", "2"}
        };
    }

    @Test(description = "Verify search portal page loads correctly")
    public void testSearchPortalPageLoads() {
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        
        Assert.assertTrue(searchPortalPage.isPageLoaded(), "Search portal page should be loaded");
        Assert.assertTrue(searchPortalPage.isSearchFormDisplayed(), "Search form should be displayed");
    }

    @Test(dataProvider = "validFlightSearchData", description = "Test valid flight search scenarios")
    public void testValidFlightSearch(String date, String source, String destination, String persons) {
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        
        SearchResultsPage searchResultsPage = searchPortalPage.searchFlights(date, source, destination, persons);
        
        Assert.assertTrue(searchResultsPage.isPageLoaded(), "Search results page should be loaded");
        Assert.assertTrue(searchResultsPage.areFlightsAvailable(), "Flights should be available for valid search");
        
        // Verify search details are displayed
        String searchDetails = searchResultsPage.getSearchDetails();
        Assert.assertTrue(searchDetails.contains(source), "Search details should contain source");
        Assert.assertTrue(searchDetails.contains(destination), "Search details should contain destination");
        Assert.assertTrue(searchDetails.contains(persons), "Search details should contain number of persons");
    }

    @Test(dataProvider = "invalidFlightSearchData", description = "Test invalid flight search scenarios")
    public void testInvalidFlightSearch(String date, String source, String destination, String persons) {
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        
        SearchResultsPage searchResultsPage = searchPortalPage.searchFlights(date, source, destination, persons);
        
        Assert.assertTrue(searchResultsPage.isPageLoaded(), "Search results page should be loaded");
        // For same source and destination, no flights should be available
        Assert.assertFalse(searchResultsPage.areFlightsAvailable(), "No flights should be available for same source and destination");
    }

    @Test(description = "Test individual form field functionality")
    public void testSearchFormFields() {
        HomePage homePage = new HomePage(driver);
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        
        // Test date field
        searchPortalPage.enterDate("2024-07-01");
        
        // Test source selection
        searchPortalPage.selectSource("India");
        
        // Test destination selection
        searchPortalPage.selectDestination("USA");
        
        // Test persons selection
        searchPortalPage.selectPersons("2");
        
        // Verify form is still displayed after filling fields
        Assert.assertTrue(searchPortalPage.isSearchFormDisplayed(), "Search form should still be displayed");
    }
} 