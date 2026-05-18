package com.amalw.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentManager {

	private static ExtentReports extent;

	private ExtentManager() {
	}

	public static ExtentReports getInstance() {

		if (extent == null) {

			ExtentSparkReporter spark = new ExtentSparkReporter("reports/index.html");
			spark.config().setReportName("Automation Test Results");
			spark.config().setDocumentTitle("Test Execution Report");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			extent.setSystemInfo("Framework", "Selenium Parallel");
			extent.setSystemInfo("Author", "Amal");

		}
		return extent;
	}

}
