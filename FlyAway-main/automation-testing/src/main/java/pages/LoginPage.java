package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//h2/b[contains(text(),'Login')]");
    private By usernameInput = By.id("inputEmail");
    private By passwordInput = By.id("inputPassword");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By formContainer = By.className("form-container");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if login page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Enter username
     */
    public LoginPage enterUsername(String username) {
        sendKeys(usernameInput, username);
        return this;
    }

    /**
     * Enter password
     */
    public LoginPage enterPassword(String password) {
        sendKeys(passwordInput, password);
        return this;
    }

    /**
     * Fill login credentials
     */
    public LoginPage fillLoginCredentials(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        return this;
    }

    /**
     * Click login button
     */
    public AdminDashboardPage clickLogin() {
        click(loginButton);
        return new AdminDashboardPage(driver);
    }

    /**
     * Complete login process
     */
    public AdminDashboardPage login(String username, String password) {
        fillLoginCredentials(username, password);
        return clickLogin();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }

    /**
     * Check if form is displayed
     */
    public boolean isFormDisplayed() {
        return isElementDisplayed(formContainer);
    }
} 