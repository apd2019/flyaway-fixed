package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ThankYouPage extends BasePage {
    
    // Locators
    private By thankYouTitle = By.xpath("//h2[contains(text(),'Thank You')]");
    private By bookingConfirmationText = By.xpath("//p[contains(text(),'Your ticket has been booked')]");
    private By printTicketButton = By.xpath("//button[contains(text(),'Print Ticket')]");
    private By ticketSummary = By.xpath("//h3[contains(text(),'Ticket Summary')]");
    private By passengerSummary = By.xpath("//h3[contains(text(),'Passenger Summary')]");
    private By paymentSummary = By.xpath("//h3[contains(text(),'Payment Summary')]");
    private By totalPaidText = By.xpath("//h2[contains(text(),'Total Paid')]");

    public ThankYouPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if thank you page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(thankYouTitle);
    }

    /**
     * Get thank you title
     */
    public String getThankYouTitle() {
        return getText(thankYouTitle);
    }

    /**
     * Get booking confirmation text
     */
    public String getBookingConfirmationText() {
        return getText(bookingConfirmationText);
    }

    /**
     * Check if print ticket button is displayed
     */
    public boolean isPrintTicketButtonDisplayed() {
        return isElementDisplayed(printTicketButton);
    }

    /**
     * Click print ticket button
     */
    public void clickPrintTicket() {
        click(printTicketButton);
    }

    /**
     * Get ticket summary text
     */
    public String getTicketSummary() {
        return getText(ticketSummary);
    }

    /**
     * Get passenger summary text
     */
    public String getPassengerSummary() {
        return getText(passengerSummary);
    }

    /**
     * Get payment summary text
     */
    public String getPaymentSummary() {
        return getText(paymentSummary);
    }

    /**
     * Get total paid amount
     */
    public String getTotalPaidAmount() {
        return getText(totalPaidText);
    }

    /**
     * Verify booking confirmation
     */
    public boolean isBookingConfirmed() {
        return isElementDisplayed(thankYouTitle) && 
               isElementDisplayed(bookingConfirmationText) &&
               isElementDisplayed(ticketSummary);
    }
} 