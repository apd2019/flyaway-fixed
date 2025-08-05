package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.SearchPortalPage;
import pages.LoginPage;

public class HomePageTest extends BaseTest {

    @Test(description = "Verify homepage loads correctly")
    public void testHomePageLoads() {
        HomePage homePage = new HomePage(driver);
        
        Assert.assertTrue(homePage.isPageLoaded(), "Homepage should be loaded");
        Assert.assertTrue(homePage.isLogoDisplayed(), "FlyAway logo should be displayed");
        Assert.assertEquals(homePage.getPageTitleText(), "Ready to FlyAway?", "Page title should match");
        Assert.assertTrue(homePage.getSubtitleText().contains("Book International Flight Tickets"), "Subtitle should contain expected text");
    }

    @Test(description = "Verify Book Flights button navigates to search portal")
    public void testBookFlightsNavigation() {
        HomePage homePage = new HomePage(driver);
        
        SearchPortalPage searchPortalPage = homePage.clickBookFlights();
        
        Assert.assertTrue(searchPortalPage.isPageLoaded(), "Search portal page should be loaded");
        Assert.assertTrue(searchPortalPage.isSearchFormDisplayed(), "Search form should be displayed");
    }

    @Test(description = "Verify Admin Login button navigates to login page")
    public void testAdminLoginNavigation() {
        HomePage homePage = new HomePage(driver);
        
        LoginPage loginPage = homePage.clickAdminLogin();
        
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should be loaded");
        Assert.assertTrue(loginPage.isFormDisplayed(), "Login form should be displayed");
    }
} 