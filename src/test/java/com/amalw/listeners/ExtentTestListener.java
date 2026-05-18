package com.amalw.listeners;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.MDC;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.amalw.driver.DriverFactory;
import com.amalw.logging.FrameworkLogger;
import com.amalw.reports.ExtentLogger;
import com.amalw.reports.ExtentManager;
import com.amalw.reports.ExtentTestManager;
import com.amalw.utils.ScreenshotManager;
import com.aventstack.extentreports.ExtentTest;

public class ExtentTestListener implements ITestListener {

	private static final Logger logger = FrameworkLogger.getLogger(ExtentTestListener.class);

	@Override
	public void onStart(ITestContext context) {

		logger.info("========== TEST EXECUTION STARTED ==========");
		ExtentManager.getInstance();
		logger.info("Extent report initialized");
	}

	@Override
	public void onTestStart(ITestResult result) {

		String testName = buildTestName(result);
		logger.info("STARTING TEST: {}", testName);
		ExtentTest test = ExtentManager.getInstance().createTest(testName);
		ExtentTestManager.setTest(test);
		MDC.put("testName", testName);
		ExtentLogger.info("Test Started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		String testName = buildTestName(result);
		logger.info("TEST PASSED: {}", testName);
		
	}

	@Override
	public void onTestFailure(ITestResult result) {

		WebDriver driver = DriverFactory.getDriver();
		String className = result.getTestClass().getRealClass().getSimpleName();
		String methodName = result.getMethod().getMethodName();

		logger.error("TEST FAILED: {} | reason={}", methodName, result.getThrowable().getMessage());

		ExtentTest test = ExtentTestManager.getTest();
		test.fail(result.getThrowable());

		if (driver != null) {
			try {
				String path = ScreenshotManager.screenCapture(driver, className, methodName);

				test.addScreenCaptureFromPath(path);
				logger.info("Failure screenshot attached: {}", path);

				// Prints the trace
				ExtentLogger.fail("Screenshot captured on failure");

			} catch (Exception e) {
				logger.error("Failed to capture screenshot for test: {}", methodName, e);
			}
		} else {
			logger.warn("Screenshot skipped because WebDriver is null");
		}
		ExtentLogger.fail("Test Failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		String testName = buildTestName(result);
		
		logger.warn("TEST SKIPPED: {}", testName);
		
		ExtentLogger.info("Test skipped");
		
		ExtentTestManager.getTest().skip(result.getThrowable());
	}

	@Override
	public void onFinish(ITestContext context) {
		
		logger.info("Flushing Extent Reports");
		
		ExtentManager.getInstance().flush();
		
		ExtentTestManager.unload();
		
		MDC.clear();
		
		logger.info("========== TEST EXECUTION COMPLETED ==========");
	}

	private String buildTestName(ITestResult result) {

		String methodName = result.getMethod().getMethodName();

		Object[] parameters = result.getParameters();

		if (parameters.length > 0) {

			return methodName + " - " + parameters[0];
		}

		return methodName;
	}

}
