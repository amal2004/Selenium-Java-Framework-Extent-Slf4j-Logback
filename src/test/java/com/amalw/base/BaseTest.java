package com.amalw.base;

import org.slf4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.amalw.driver.DriverFactory;
import com.amalw.logging.FrameworkLogger;
import com.amalw.reports.ExtentLogger;
import com.amalw.reports.ExtentManager;
import com.amalw.reports.ExtentTestManager;


/* BaseTest is the foundation for all test classes. All test classes extend the BaseTest */

public class BaseTest {
	
	private static final Logger LOGGER=FrameworkLogger.getLogger(BaseTest.class);


	// Runs before each test method
	@BeforeMethod(alwaysRun = true)
	@Parameters("browser")
	public void setUp(@Optional("chrome") String browser) throws Exception {
		
		ExtentLogger.info("===== TEST SETUP STARTED =====");
		LOGGER.info("Initializing test execution | browser={}", browser);
		
		try {
			
			DriverFactory.initDriver(browser);
			LOGGER.info("Driver initialization completed successfully");
			
		} catch (Exception e) {
			LOGGER.error("Test setup failed", e);
		}
	}

	// Runs after each test method
	@AfterMethod(alwaysRun = true)
	public void tearDown() {

		LOGGER.info("========== TEST TEARDOWN STARTED ==========");

		try {
			DriverFactory.quitDriver();
			LOGGER.info("Driver cleanup completed successfully");

		} catch (Exception e) {
			LOGGER.error("Error during test teardown", e);
		}

	}

}
