package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminDashboardPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//h2/b[contains(text(),'Admin Dashboard')]");
    private By addFlightLink = By.xpath("//button[contains(text(),'Add new Flight')]");
    private By showBookingsLink = By.xpath("//button[contains(text(),'Previous bookings')]");
    private By changePasswordLink = By.xpath("//button[contains(text(),'Change Password')]");
    private By logoutLink = By.xpath("//button[contains(text(),'Logout')]");

    public AdminDashboardPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if admin dashboard is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Click on Add Flight link
     */
    public AddFlightPage clickAddFlight() {
        click(addFlightLink);
        return new AddFlightPage(driver);
    }

    /**
     * Click on Show Bookings link
     */
    public ShowBookingsPage clickShowBookings() {
        click(showBookingsLink);
        return new ShowBookingsPage(driver);
    }

    /**
     * Click on Change Password link
     */
    public ChangePasswordPage clickChangePassword() {
        click(changePasswordLink);
        return new ChangePasswordPage(driver);
    }

    /**
     * Click on Logout link
     */
    public HomePage clickLogout() {
        click(logoutLink);
        return new HomePage(driver);
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }
} 