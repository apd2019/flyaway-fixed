package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    
    // Locators
    private By bookFlightsButton = By.xpath("//a[contains(text(),'Book Flights')]");
    private By adminLoginButton = By.xpath("//a[contains(text(),'Admin Login')]");
    private By flyawayLogo = By.xpath("//img[@src='img/favicon.png']");
    private By pageTitle = By.xpath("//span[contains(text(),'Ready to FlyAway?')]");
    private By subtitle = By.xpath("//span[contains(text(),'Book International Flight Tickets')]");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Click on Book Flights button
     */
    public SearchPortalPage clickBookFlights() {
        click(bookFlightsButton);
        return new SearchPortalPage(driver);
    }

    /**
     * Click on Admin Login button
     */
    public LoginPage clickAdminLogin() {
        click(adminLoginButton);
        return new LoginPage(driver);
    }

    /**
     * Check if FlyAway logo is displayed
     */
    public boolean isLogoDisplayed() {
        return isElementDisplayed(flyawayLogo);
    }

    /**
     * Get page title text
     */
    public String getPageTitleText() {
        return getText(pageTitle);
    }

    /**
     * Get subtitle text
     */
    public String getSubtitleText() {
        return getText(subtitle);
    }

    /**
     * Verify homepage is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle) && isElementDisplayed(bookFlightsButton);
    }
} 