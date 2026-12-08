package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComputersPage {
	WebDriver driver;

	public ComputersPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='page-title']/h1")
	WebElement pageTitle;

	@FindBy(xpath = "//a[@title='Show products in category Desktops']")
	WebElement desktopsBtn;

	
	public void clickDesktops() {
		desktopsBtn.click();
	}
}
