package com.amalw.tests;

import java.util.UUID;

import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.amalw.base.BaseTest;
import com.amalw.logging.FrameworkLogger;
import com.amalw.pages.RegisterPage;
import com.amalw.reports.ExtentLogger;

/*
 * RegistrationTest validates user registration
 * functionality using multiple datasets.
 */
public class RegistrationTest extends BaseTest {

	private static final Logger logger = FrameworkLogger.getLogger(RegistrationTest.class);

	@DataProvider(name = "registrationData", parallel = true)
	public Object[][] getRegistrationData() {

		return new Object[][] { { "John", "Doe", "male", "ABC", "Pass123!", "Pass123!" },
				{ "Emma", "Stone", "female", "CDE", "Pass123!", "Pass123!" },
				{ "Tim", "James", "male", "GHTG", "Pas4s123!", "Pass123!" },
				{ "Liam", "Brown", "male", "EFG", "Pass123!", "Pass123!" } };
	}

	@Test(dataProvider = "registrationData")
	public void testRegistration(String firstName, String lastName, String gender, String company, String password,
			String confirmPassword) {

		String fullName = firstName + " " + lastName;
		String email = generateEmail();

		logger.info("Starting registration test for user={}", fullName);
		ExtentLogger.info("Registration test started for user: "+ fullName );

		RegisterPage registerPage = new RegisterPage();

		ExtentLogger.action("Open registration page");
		registerPage.open();

		ExtentLogger.action("Select gender: " + gender);
		registerPage.selectGender(gender);

		ExtentLogger.action("Fill registration form");
		registerPage.fillForm(firstName, lastName, email, company, password, confirmPassword);

		ExtentLogger.action("Submit registration form");
		registerPage.submit();

		ExtentLogger.validation("Verify registration completed successfully");

		boolean registrationSuccess = registerPage.isRegistrationSuccessful();

		Assert.assertTrue(registrationSuccess, "Registration success message was not displayed");

		String confirmationMessage = registerPage.getConfirmationMessage();

		logger.info("Registration completed successfully | user={} | message={}", fullName, confirmationMessage);

		ExtentLogger.pass("Registration successful: " + confirmationMessage);

		Assert.assertTrue(confirmationMessage.contains("registration completed"), "Unexpected confirmation message");
	}

	private String generateEmail() {

		String email = UUID.randomUUID().toString() + "@example.com";

		logger.debug("Generated test email: {}", email);

		return email;
	}
}