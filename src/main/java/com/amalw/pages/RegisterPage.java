package com.amalw.pages;

import org.openqa.selenium.By;
import org.slf4j.Logger;
import com.amalw.config.ConfigManager;
import com.amalw.logging.FrameworkLogger;

/* Provides actions to interact with registration form elements */

public class RegisterPage extends BasePage {
	
	private static final Logger logger = FrameworkLogger.getLogger(RegisterPage.class);

	// Locators
	private By genderMale = By.id("gender-male");
	private By genderFemale = By.id("gender-female");
	private By firstName = By.id("FirstName");
	private By lastName = By.id("LastName");
	private By email = By.id("Email");
	private By company = By.id("Company");
	private By password = By.id("Password");
	private By confirmPassword = By.id("ConfirmPassword");
	private By registerButton = By.id("register-button");
	private By successMsg = By.cssSelector("div.result");
	private By emailError = By.id("Email-error");

	public void open() {
		String url = ConfigManager.get("base.url") + "/register";
        logger.info("Opening registration page");       
		navigateTo(url);
	}

	public void selectGender(String gender) {
		
		logger.info("Selecting gender: {}", gender);

        if (gender.equalsIgnoreCase("male")) {
            click(genderMale);

        } else if (gender.equalsIgnoreCase("female")) {
            click(genderFemale);

        } else {
            logger.warn("Unsupported gender value: {}", gender);
        }
	}

	public RegisterPage fillForm(String fName, String lName, String emailAddr, String comp, String pwd, String conPwd) {
		logger.info("Filling registration form for user: {} {}", fName, lName);

		type(firstName, fName);
		type(lastName, lName);
		type(email, emailAddr);
		type(company, comp);
		type(password, pwd);
		type(confirmPassword, conPwd);
		return this;
	}

	public RegisterPage submit() {
		logger.info("Submitting registration form");
        click(registerButton);
        return this;
	}

	public boolean isRegistrationSuccessful() {
		
		logger.info("Validating registration success");
		boolean status = isElementDisplayed(successMsg, 5);

		if (status) {
			logger.info("Registration successful");
			
		} else {
			logger.error("Registration success message not displayed");
		}

		return status;
	}

	// Check if email validation error is displayed
	public boolean isEmailErrorDisplayed() {
		logger.info("Checking email validation error");
		return isElementDisplayed(emailError, 5);
	}

	// Get success confirmation message text
	public String getConfirmationMessage() {
		logger.info("Retrieving registration confirmation message");
		return getText(successMsg);
	}
}