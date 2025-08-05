package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchResultsPage extends BasePage {
    
    // Locators
    private By searchResultsTitle = By.xpath("//h2/span/strong[contains(text(),'Search Results')]");
    private By flightTable = By.className("table");
    private By flightRows = By.xpath("//tbody/tr");
    private By bookFlightButtons = By.xpath("//input[@value='Book This Flight']");
    private By flightNames = By.xpath("//tbody/tr/td[1]");
    private By flightPrices = By.xpath("//tbody/tr/td[5]");
    private By searchDetails = By.xpath("//p[contains(text(),'Showing available flights')]");

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if search results page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(searchResultsTitle);
    }

    /**
     * Get search results title
     */
    public String getSearchResultsTitle() {
        return getText(searchResultsTitle);
    }

    /**
     * Get number of flights found
     */
    public int getNumberOfFlights() {
        List<WebElement> flights = driver.findElements(flightRows);
        return flights.size();
    }

    /**
     * Check if flights are available
     */
    public boolean areFlightsAvailable() {
        return getNumberOfFlights() > 0;
    }

    /**
     * Get flight names
     */
    public List<String> getFlightNames() {
        List<WebElement> elements = driver.findElements(flightNames);
        return elements.stream()
                .map(WebElement::getText)
                .toList();
    }

    /**
     * Get flight prices
     */
    public List<String> getFlightPrices() {
        List<WebElement> elements = driver.findElements(flightPrices);
        return elements.stream()
                .map(WebElement::getText)
                .toList();
    }

    /**
     * Book first available flight
     */
    public BookingDetailsPage bookFirstFlight() {
        List<WebElement> bookButtons = driver.findElements(bookFlightButtons);
        if (!bookButtons.isEmpty()) {
            click(By.xpath("(//input[@value='Book This Flight'])[1]"));
            return new BookingDetailsPage(driver);
        } else {
            throw new RuntimeException("No flights available to book");
        }
    }

    /**
     * Book flight by index (1-based)
     */
    public BookingDetailsPage bookFlightByIndex(int index) {
        List<WebElement> bookButtons = driver.findElements(bookFlightButtons);
        if (index > 0 && index <= bookButtons.size()) {
            click(By.xpath("(//input[@value='Book This Flight'])[" + index + "]"));
            return new BookingDetailsPage(driver);
        } else {
            throw new RuntimeException("Invalid flight index: " + index);
        }
    }

    /**
     * Get search details text
     */
    public String getSearchDetails() {
        return getText(searchDetails);
    }

    /**
     * Wait for search results to load
     */
    public void waitForSearchResults() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(flightTable));
    }
} 