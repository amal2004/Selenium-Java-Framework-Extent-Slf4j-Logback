package com.amalw.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.MDC;

import com.amalw.config.ConfigManager;
import com.amalw.enums.BrowserType;
import com.amalw.exceptions.FrameworkException;
import com.amalw.logging.FrameworkLogger;

/* DriverFactory creates and manages thread-safe WebDriver instances */
public final class DriverFactory {

	private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	private static final Logger logger = FrameworkLogger.getLogger(DriverFactory.class);
	private static final int pageLoadTimeout = ConfigManager.getInt("pageLoadTimeout", 60);

	private DriverFactory() {
	}

	// Returns the WebDriver instance associated with the current thread
	public static WebDriver getDriver() {
		if (tlDriver.get() == null) {
			throw new FrameworkException("WebDriver is not initialized for current thread");
		}
		return tlDriver.get();
	}

	// Initializes WebDriver based on the specified browser type
	public static void initDriver(String browserName) {
		
		if (tlDriver.get() != null) {
			logger.warn("WebDriver already exists for thread: {}", Thread.currentThread().getId());
			return;
		}

		long startTime = System.currentTimeMillis();
		
		try {
			logger.info("========= DRIVER INITIALIZATION STARTED =========");

			// If no browser name is passed, get it from properties file
			String browserValue = (browserName == null || browserName.isBlank()) ? ConfigManager.get("browser"): browserName;

			// Convert the browser string value into a BrowserType enum
			BrowserType browser = BrowserType.from(browserValue);
			
			boolean headless = ConfigManager.getBoolean("headless", false);

			// Add MDC tracking for logs
			MDC.put("browser", browser.name());
			MDC.put("threadId", String.valueOf(Thread.currentThread().getId()));
			
			logger.info("=== DRIVER INITIALIZATION STARTED === browser={} | headless={}", browser, headless);

			WebDriver driver = BrowserManager.createDriver(browser, headless);

			// Apply additional configurations to the driver
			configureDriver(driver, headless);

			tlDriver.set(driver);

			long duration = System.currentTimeMillis() - startTime;

			logger.info("WebDriver initialized successfully in {} ms", duration);

		} catch (Exception e) {
			logger.error("Failed to initialize WebDriver", e);
			throw new FrameworkException("Driver initialization failed: " + e.getMessage());
		}

	}

	private static void configureDriver(WebDriver driver, boolean headless) {
		
		long start = System.currentTimeMillis();

		logger.info("Applying browser configurations");

		try {
			if (!headless) {
				logger.debug("Maximizing browser window");
				driver.manage().window().maximize();
			}

			// Disable implicit wait to avoid the conflicts
			driver.manage().timeouts().implicitlyWait(Duration.ZERO);
			logger.debug("Implicit wait disabled");
			
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
			logger.debug("Page load timeout configured: {} seconds", pageLoadTimeout);
			
			long duration = System.currentTimeMillis() - start;
			logger.debug("Driver configuration completed in {} ms", duration);

		} catch (Exception e) {
			logger.error("Failed to configure browser session", e);
			throw new FrameworkException("Driver configuration failed");
		}

	}

	// Quits the driver and removes it from ThreadLocal storage
	public static void quitDriver() {

		WebDriver driver = tlDriver.get();

		if (driver == null) {
			logger.warn("Attempted to quit driver but no driver found for thread");
			return;
		}

		try {
			logger.info("Closing WebDriver session | thread={}", Thread.currentThread().getId());
			driver.quit();
			logger.info("WebDriver session closed successfully");

		} catch (Exception e) {
			logger.error("Failed to close WebDriver session", e);
			
		} finally {
			
			tlDriver.remove();
			MDC.clear();
			logger.debug("ThreadLocal and MDC cleared");
		}
	}
}
