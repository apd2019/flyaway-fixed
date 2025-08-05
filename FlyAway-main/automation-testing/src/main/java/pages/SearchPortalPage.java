package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class SearchPortalPage extends BasePage {
    
    // Locators
    private By dateInput = By.id("date");
    private By sourceSelect = By.id("source");
    private By destinationSelect = By.id("destination");
    private By personsSelect = By.id("persons");
    private By searchButton = By.xpath("//button[@type='submit']");
    private By pageTitle = By.xpath("//h2/b[contains(text(), 'FlyAway')]");
    private By formContainer = By.className("form-container");

    public SearchPortalPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Enter travel date
     */
    public SearchPortalPage enterDate(String date) {
        sendKeys(dateInput, date);
        return this;
    }

    /**
     * Select source location
     */
    public SearchPortalPage selectSource(String source) {
        Select sourceDropdown = new Select(driver.findElement(sourceSelect));
        sourceDropdown.selectByVisibleText(source);
        logger.info("Selected source: {}", source);
        return this;
    }

    /**
     * Select destination location
     */
    public SearchPortalPage selectDestination(String destination) {
        Select destinationDropdown = new Select(driver.findElement(destinationSelect));
        destinationDropdown.selectByVisibleText(destination);
        logger.info("Selected destination: {}", destination);
        return this;
    }

    /**
     * Select number of persons
     */
    public SearchPortalPage selectPersons(String persons) {
        Select personsDropdown = new Select(driver.findElement(personsSelect));
        personsDropdown.selectByVisibleText(persons);
        logger.info("Selected persons: {}", persons);
        return this;
    }

    /**
     * Click search button
     */
    public SearchResultsPage clickSearch() {
        click(searchButton);
        return new SearchResultsPage(driver);
    }

    /**
     * Search for flights with all parameters
     */
    public SearchResultsPage searchFlights(String date, String source, String destination, String persons) {
        enterDate(date);
        selectSource(source);
        selectDestination(destination);
        selectPersons(persons);
        return clickSearch();
    }

    /**
     * Check if search form is displayed
     */
    public boolean isSearchFormDisplayed() {
        return isElementDisplayed(formContainer);
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return getText(this.pageTitle);
    }

    /**
     * Verify page is loaded
     */
    public boolean isPageLoaded() {
        return isElementDisplayed(pageTitle) && isElementDisplayed(dateInput);
    }
} 