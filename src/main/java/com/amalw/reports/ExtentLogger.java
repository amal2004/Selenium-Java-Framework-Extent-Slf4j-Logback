package com.amalw.reports;

import com.aventstack.extentreports.ExtentTest;

public final class ExtentLogger {

	private ExtentLogger() {
	}

	private static ExtentTest get() {
		return ExtentTestManager.getTest();
	}

	private static String format(String level, String message) {
		return String.format("[%s] %s", level, message);
	}

	public static void info(String message) {
		log("INFO", message);
	}

	public static void action(String message) {
		log("ACTION", message);
	}

	public static void validation(String message) {
		log("VALIDATION", message);
	}

	public static void config(String message) {
		log("CONFIG", message);
	}

	public static void driver(String message) {
		log("DRIVER", message);
	}

	public static void pass(String message) {
		log("PASS", message);
	}

	public static void fail(String message) {
		log("FAIL", message);
	}

	public static void error(String message) {
		log("ERROR", message);
	}

	private static void log(String level, String message) {
		String formatted = format(level, message);

		if (get() != null) {
			switch (level) {
			case "PASS":
				get().pass(formatted);
				break;
			case "FAIL":
				get().fail(formatted);
				break;
			default:
				get().info(formatted);
			}
		} else {
			System.out.println(formatted);
		}
	}
}