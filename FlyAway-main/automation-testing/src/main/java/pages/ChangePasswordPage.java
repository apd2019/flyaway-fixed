package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ChangePasswordPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//h1[contains(text(),'Change Password')]");
    private By currentPasswordInput = By.id("current_password");
    private By newPasswordInput = By.id("new_password");
    private By confirmPasswordInput = By.id("confirm_password");
    private By changePasswordButton = By.xpath("//button[@type='submit']");

    public ChangePasswordPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if change password page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Enter current password
     */
    public ChangePasswordPage enterCurrentPassword(String password) {
        sendKeys(currentPasswordInput, password);
        return this;
    }

    /**
     * Enter new password
     */
    public ChangePasswordPage enterNewPassword(String password) {
        sendKeys(newPasswordInput, password);
        return this;
    }

    /**
     * Enter confirm password
     */
    public ChangePasswordPage enterConfirmPassword(String password) {
        sendKeys(confirmPasswordInput, password);
        return this;
    }

    /**
     * Fill all password fields
     */
    public ChangePasswordPage fillPasswordDetails(String currentPassword, String newPassword, String confirmPassword) {
        enterCurrentPassword(currentPassword);
        enterNewPassword(newPassword);
        enterConfirmPassword(confirmPassword);
        return this;
    }

    /**
     * Click change password button
     */
    public AdminDashboardPage clickChangePassword() {
        click(changePasswordButton);
        return new AdminDashboardPage(driver);
    }

    /**
     * Complete change password process
     */
    public AdminDashboardPage changePassword(String currentPassword, String newPassword, String confirmPassword) {
        fillPasswordDetails(currentPassword, newPassword, confirmPassword);
        return clickChangePassword();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }
} 