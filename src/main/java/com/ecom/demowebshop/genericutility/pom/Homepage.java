package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class Homepage {
	WebDriver driver;
	WebDriverUtility wLib;

	public Homepage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Register")
	WebElement registerLink;

	@FindBy(linkText = "Log in")
	WebElement loginLink;

	@FindBy(linkText = "Log out")
	WebElement logoutLink;

	@FindBy(xpath = "(//ul[@class='top-menu']//a[contains(text(),'Computers')])[1]")
	WebElement computersLink;

	@FindBy(xpath = "//span[text()='Shopping cart']")
	WebElement shoppingCartLink;

	public void clickRegister() {
		registerLink.click();
	}

	public void clickLogin() {
		wLib.waitForClickable(loginLink);
		loginLink.click();
	}

	public void clickLogout() {
		wLib.waitForClickable(logoutLink);
		logoutLink.click();
		wLib.waitForVisible(loginLink);
	}

	public void clickComputers() {
		wLib.waitForClickable(computersLink);
		computersLink.click();
	}

	public void clickShoppingCart() {
		wLib.waitForClickable(shoppingCartLink);
		shoppingCartLink.click();
	}
}
