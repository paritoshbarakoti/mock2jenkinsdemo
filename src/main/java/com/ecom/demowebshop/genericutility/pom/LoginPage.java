package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class LoginPage {
	WebDriver driver;
	WebDriverUtility wLib;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@id='Email']")
	WebElement emailTf;

	@FindBy(xpath = "//input[@id='Password']")
	WebElement passwordTf;

	@FindBy(xpath = "//input[@value='Log in']")
	WebElement loginBtn;

	@FindBy(linkText = "Log out")
	WebElement logoutLink;

	public void login(String email, String password) {
		emailTf.sendKeys(email);
		passwordTf.sendKeys(password);
		loginBtn.click();
		wLib.waitForVisible(logoutLink);
	}
}
