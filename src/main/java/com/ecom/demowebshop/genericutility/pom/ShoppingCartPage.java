package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class ShoppingCartPage {
	WebDriver driver;
	WebDriverUtility wLib;

	public ShoppingCartPage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//select[@class='country-input']")
	WebElement countryDropdown;

	@FindBy(xpath = "//select[@id='StateProvinceId']")
	WebElement stateDropdown;

	@FindBy(xpath = "//input[@id='termsofservice']")
	WebElement termsCheckbox;

	@FindBy(xpath = "//button[@id='checkout']")
	WebElement checkoutBtn;

	public void selectDeliveryAddress(String country, String state) {
		wLib.waitForVisible(countryDropdown);
		new Select(countryDropdown).selectByVisibleText(country);
		wLib.waitForTextInElement(stateDropdown, state);
		new Select(stateDropdown).selectByVisibleText(state);
	}

	public void acceptTermsOfService() {
		termsCheckbox.click();
	}

	public void clickCheckout() {
		checkoutBtn.click();
	}
}
