package com.amalw.reports;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestManager {

	private static final ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

	private ExtentTestManager() {
	}

	public static void setTest(ExtentTest test) {
		tlTest.set(test);
	}

	public static ExtentTest getTest() {
		return tlTest.get();
	}

	public static void unload() {
		tlTest.remove();
	}
}
