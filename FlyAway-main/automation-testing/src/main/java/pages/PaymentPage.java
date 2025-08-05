package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaymentPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//h1[contains(text(),'Checkout')]");
    private By nameOnCardInput = By.id("name_on_card");
    private By cardNumberInput = By.id("card_details");
    private By confirmPaymentButton = By.xpath("//button[@type='submit']");
    private By totalFareText = By.xpath("//p[contains(text(),'Total fare')]");
    private By formContainer = By.className("form-container");

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if payment page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Enter name on card
     */
    public PaymentPage enterNameOnCard(String name) {
        sendKeys(nameOnCardInput, name);
        return this;
    }

    /**
     * Enter card number
     */
    public PaymentPage enterCardNumber(String cardNumber) {
        sendKeys(cardNumberInput, cardNumber);
        return this;
    }

    /**
     * Fill payment details
     */
    public PaymentPage fillPaymentDetails(String nameOnCard, String cardNumber) {
        enterNameOnCard(nameOnCard);
        enterCardNumber(cardNumber);
        return this;
    }

    /**
     * Click confirm payment button
     */
    public ThankYouPage clickConfirmPayment() {
        click(confirmPaymentButton);
        return new ThankYouPage(driver);
    }

    /**
     * Complete payment and proceed to confirmation
     */
    public ThankYouPage completePayment(String nameOnCard, String cardNumber) {
        fillPaymentDetails(nameOnCard, cardNumber);
        return clickConfirmPayment();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }

    /**
     * Get total fare text
     */
    public String getTotalFareText() {
        return getText(totalFareText);
    }

    /**
     * Check if form is displayed
     */
    public boolean isFormDisplayed() {
        return isElementDisplayed(formContainer);
    }
} 