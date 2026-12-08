package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class ProductDetailsPage {
	WebDriver driver;
	WebDriverUtility wLib;

	public ProductDetailsPage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//ul[@class='option-list']//li[label[normalize-space()='Slow']]/input[@type='radio']")
	WebElement slowProcessorRadio;

	@FindBy(xpath = "//ul[@class='option-list']//li[label[contains(text(),'8 GB')]]/input[@type='radio']")
	WebElement ram8GbRadio;

	@FindBy(xpath = "//ul[@class='option-list']//li[label[contains(text(),'400 GB')]]/input[@type='radio']")
	WebElement hdd400GbRadio;

	@FindBy(xpath = "//ul[@class='option-list']//li[label[contains(text(),'Image Viewer')]]/input[@type='checkbox']")
	WebElement imageViewerCheckbox;

	@FindBy(xpath = "//input[starts-with(@id,'add-to-cart-button')]")
	WebElement addToCartBtn;

	@FindBy(xpath = "//div[@id='bar-notification']//p[@class='content']")
	WebElement notificationMessage;

	public void configurePc() {
		wLib.waitForClickable(slowProcessorRadio);
		slowProcessorRadio.click();
		ram8GbRadio.click();
		hdd400GbRadio.click();
		imageViewerCheckbox.click();
	}

	public void clickAddToCart() {
		addToCartBtn.click();
	}

	public String getNotificationMessage() {
		wLib.waitForVisible(notificationMessage);
		String message = notificationMessage.getText();
		
		wLib.waitForInvisible(notificationMessage);
		return message;
	}
}
