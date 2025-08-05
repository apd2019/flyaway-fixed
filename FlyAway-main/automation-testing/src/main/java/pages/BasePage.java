package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Logger logger = LoggerFactory.getLogger(this.getClass());

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Wait for element to be clickable
     */
    protected void waitForElementToBeClickable(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for element to be visible
     */
    protected void waitForElementToBeVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Click on element with wait
     */
    protected void click(By locator) {
        waitForElementToBeClickable(locator);
        driver.findElement(locator).click();
        logger.info("Clicked on element: {}", locator);
    }

    /**
     * Send keys to element with wait
     */
    protected void sendKeys(By locator, String text) {
        waitForElementToBeVisible(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
        logger.info("Entered text '{}' in element: {}", text, locator);
    }

    /**
     * Get text from element
     */
    protected String getText(By locator) {
        waitForElementToBeVisible(locator);
        String text = driver.findElement(locator).getText();
        logger.info("Got text '{}' from element: {}", text, locator);
        return text;
    }

    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Get current URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Take screenshot on failure
     */
    public void takeScreenshot(String testName) {
        try {
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destination = Paths.get("screenshots", testName + "_" + System.currentTimeMillis() + ".png");
            Files.createDirectories(destination.getParent());
            Files.copy(screenshot.toPath(), destination);
            logger.info("Screenshot saved: {}", destination);
        } catch (IOException e) {
            logger.error("Failed to take screenshot", e);
        }
    }

    /**
     * Navigate to URL
     */
    public void navigateTo(String url) {
        driver.get(url);
        logger.info("Navigated to: {}", url);
    }
} 