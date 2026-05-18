package com.amalw.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;

import com.amalw.driver.DriverFactory;
import com.amalw.exceptions.FrameworkException;
import com.amalw.logging.FrameworkLogger;
import com.amalw.reports.ExtentLogger;

import java.time.Duration;

/* provides common WebDriver operations */

public abstract class BasePage {

	private WebDriverWait wait;
	private static final Logger logger = FrameworkLogger.getLogger(BasePage.class);
	private static final int DEFAULT_TIMEOUT = 15;

	protected WebDriver getDriver() {
		return DriverFactory.getDriver();
	}

	// Create WebDriverWait using default timeout
	protected WebDriverWait getWait() {

		if (wait == null) {
			wait = new WebDriverWait(getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
		}
		return wait;
	}

	protected void click(By locator) {
		try {
			logger.debug("Clicking element: {}", locator);
			waitForClickable(locator).click();
			
		} catch (Exception e) {
			logger.error("Failed to click element: {}", locator, e);
			throw new FrameworkException("Unable to click element: " + locator, e);
		}
	}

	protected void type(By locator, String text) {

		try {

			logger.debug("Typing into element: {}", locator);
			WebElement element = waitForVisible(locator);

			element.clear();
			element.sendKeys(text);

		} catch (Exception e) {
			logger.error("Failed to type into element: {}", locator, e);
			throw new FrameworkException("Unable to type into element: " + locator, e);
		}
	}
	

	protected String getText(By locator) {
		try {

			logger.debug("Retrieving text from element: {}", locator);
			return waitForVisible(locator).getText();

		} catch (Exception e) {
			logger.error("Failed to retrieve text from element: {}", locator, e);
			throw new FrameworkException("Unable to retrieve text from element: " + locator, e);
		}
	}
	

	protected void navigateTo(String url) {

		try {

			logger.info("Navigating to application page");
			getDriver().get(url);

		} catch (Exception e) {
			logger.error("Navigation failed", e);
			throw new FrameworkException("Failed to navigate to URL", e);
		}
	}

	
	// Check if element is displayed within given timeout
	protected boolean isElementDisplayed(By locator, int timeoutSeconds) {
		
		logger.debug("Checking visibility of element: {} | timeout={}s",locator,timeoutSeconds);       
		try {
			new WebDriverWait(getDriver(), Duration.ofSeconds(timeoutSeconds))
					.until(ExpectedConditions.visibilityOfElementLocated(locator));
			return true;
			
		} catch (TimeoutException e) {
			logger.warn("Element not visible within timeout: {}",locator); 
			
			return false;
		}
	}

	
	protected void waitForElementVisible(By locator) {
		waitForVisible(locator);
		
	}
	
	private WebElement waitForVisible(By locator) {
		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	
	private WebElement waitForClickable(By locator) {
        return getWait().until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }
	
}