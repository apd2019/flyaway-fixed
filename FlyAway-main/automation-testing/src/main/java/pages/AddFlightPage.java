package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class AddFlightPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//button[contains(text(),'Add new Flight')]");
    private By flightNameInput = By.id("name");
    private By sourceInput = By.id("source");
    private By destinationInput = By.id("destination");
    private By daysInput = By.id("days");
    private By ticketPriceInput = By.id("ticket_price");
    private By addFlightButton = By.xpath("//button[@type='submit']");

    public AddFlightPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if add flight page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Enter flight name
     */
    public AddFlightPage enterFlightName(String name) {
        sendKeys(flightNameInput, name);
        return this;
    }

    /**
     * Enter source
     */
    public AddFlightPage enterSource(String source) {
        sendKeys(sourceInput, source);
        return this;
    }

    /**
     * Enter destination
     */
    public AddFlightPage enterDestination(String destination) {
        sendKeys(destinationInput, destination);
        return this;
    }

    /**
     * Enter days
     */
    public AddFlightPage enterDays(String days) {
        sendKeys(daysInput, days);
        return this;
    }

    /**
     * Enter ticket price
     */
    public AddFlightPage enterTicketPrice(String price) {
        sendKeys(ticketPriceInput, price);
        return this;
    }

    /**
     * Fill all flight details
     */
    public AddFlightPage fillFlightDetails(String name, String source, String destination, String days, String price) {
        enterFlightName(name);
        enterSource(source);
        enterDestination(destination);
        enterDays(days);
        enterTicketPrice(price);
        return this;
    }

    /**
     * Click add flight button
     */
    public AdminDashboardPage clickAddFlight() {
        click(addFlightButton);
        return new AdminDashboardPage(driver);
    }

    /**
     * Complete add flight process
     */
    public AdminDashboardPage addFlight(String name, String source, String destination, String days, String price) {
        fillFlightDetails(name, source, destination, days, price);
        return clickAddFlight();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }
} 