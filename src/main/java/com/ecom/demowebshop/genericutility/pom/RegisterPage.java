package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class RegisterPage {
	WebDriver driver;
	WebDriverUtility wLib;

	public RegisterPage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='gender-male']")
	WebElement maleRadio;

	@FindBy(xpath = "//input[@id='gender-female']")
	WebElement femaleRadio;

	@FindBy(xpath = "//input[@id='FirstName']")
	WebElement firstNameTf;

	@FindBy(xpath = "//input[@id='LastName']")
	WebElement lastNameTf;

	@FindBy(xpath = "//input[@id='Email']")
	WebElement emailTf;

	@FindBy(xpath = "//input[@id='Password']")
	WebElement passwordTf;

	@FindBy(xpath = "//input[@id='ConfirmPassword']")
	WebElement confirmPasswordTf;

	@FindBy(xpath = "//input[@id='register-button']")
	WebElement registerBtn;

	@FindBy(xpath = "//div[@class='result']")
	WebElement resultMessage;

	@FindBy(xpath = "//div[contains(@class,'validation-summary-errors') or contains(@class,'message-error')]")
	WebElement errorMessage;

	@FindBy(xpath = "//input[@value='Continue']")
	WebElement continueBtn;

	public void registerUser(String gender, String firstName, String lastName, String email, String password,
			String confirmPassword) {
		if (gender.equalsIgnoreCase("M")) {
			maleRadio.click();
		} else {
			femaleRadio.click();
		}
		firstNameTf.sendKeys(firstName);
		lastNameTf.sendKeys(lastName);
		emailTf.sendKeys(email);
		passwordTf.sendKeys(password);
		confirmPasswordTf.sendKeys(confirmPassword);
		registerBtn.click();
	}

	public boolean isRegistrationSuccessful() {
		wLib.waitForEitherVisible(resultMessage, errorMessage);
		return driver.findElements(By.xpath("//div[@class='result']")).size() > 0;
	}

	public void clickContinue() {
		wLib.waitForClickable(continueBtn);
		continueBtn.click();
	}
}
