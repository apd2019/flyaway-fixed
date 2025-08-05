package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ShowBookingsPage extends BasePage {
    
    // Locators
    private By pageTitle = By.xpath("//h1[contains(text(),'Show Bookings')]");
    private By bookingsTable = By.className("table");
    private By bookingRows = By.xpath("//tbody/tr");
    private By bookingIds = By.xpath("//tbody/tr/td[1]");
    private By passengerNames = By.xpath("//tbody/tr/td[2]");
    private By flightIds = By.xpath("//tbody/tr/td[3]");

    public ShowBookingsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if show bookings page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle);
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }

    /**
     * Get number of bookings
     */
    public int getNumberOfBookings() {
        List<WebElement> bookings = driver.findElements(bookingRows);
        return bookings.size();
    }

    /**
     * Check if bookings are available
     */
    public boolean areBookingsAvailable() {
        return getNumberOfBookings() > 0;
    }

    /**
     * Get booking IDs
     */
    public List<String> getBookingIds() {
        List<WebElement> elements = driver.findElements(bookingIds);
        return elements.stream()
                .map(WebElement::getText)
                .toList();
    }

    /**
     * Get passenger names
     */
    public List<String> getPassengerNames() {
        List<WebElement> elements = driver.findElements(passengerNames);
        return elements.stream()
                .map(WebElement::getText)
                .toList();
    }

    /**
     * Get flight IDs
     */
    public List<String> getFlightIds() {
        List<WebElement> elements = driver.findElements(flightIds);
        return elements.stream()
                .map(WebElement::getText)
                .toList();
    }

    /**
     * Check if bookings table is displayed
     */
    public boolean isBookingsTableDisplayed() {
        return isElementDisplayed(bookingsTable);
    }
} 