package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BookingDetailsPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//h1[contains(text(),'Booking Details')]");
    private By passengerNameInput = By.id("pname");
    private By emailInput = By.id("email");
    private By phoneInput = By.id("phone");
    private By submitButton = By.xpath("//button[@type='submit']");
    private By formContainer = By.className("form-container");

    public BookingDetailsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if booking details page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Enter passenger name
     */
    public BookingDetailsPage enterPassengerName(String name) {
        sendKeys(passengerNameInput, name);
        return this;
    }

    /**
     * Enter email address
     */
    public BookingDetailsPage enterEmail(String email) {
        sendKeys(emailInput, email);
        return this;
    }

    /**
     * Enter phone number
     */
    public BookingDetailsPage enterPhone(String phone) {
        sendKeys(phoneInput, phone);
        return this;
    }

    /**
     * Fill all passenger details
     */
    public BookingDetailsPage fillPassengerDetails(String name, String email, String phone) {
        enterPassengerName(name);
        enterEmail(email);
        enterPhone(phone);
        return this;
    }

    /**
     * Click submit button
     */
    public PaymentPage clickSubmit() {
        click(submitButton);
        return new PaymentPage(driver);
    }

    /**
     * Complete booking details and proceed to payment
     */
    public PaymentPage completeBookingDetails(String name, String email, String phone) {
        fillPassengerDetails(name, email, phone);
        return clickSubmit();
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