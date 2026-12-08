package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class DesktopsPage {
	WebDriver driver;
	WebDriverUtility wLib;

	public DesktopsPage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//select[@id='products-orderby']")
	WebElement sortByDropdown;

	@FindBy(xpath = "//select[@id='products-pagesize']")
	WebElement displayDropdown;

	@FindBy(xpath = "//select[@id='products-viewmode']")
	WebElement viewAsDropdown;

	@FindBy(xpath = "(//input[@value='Add to cart'])[1]")
	WebElement firstAddToCartBtn;

	public void selectSortBy(String option) {
		wLib.waitForVisible(sortByDropdown);
		new Select(sortByDropdown).selectByVisibleText(option);
		wLib.waitForUrlContains("orderby=");
		wLib.waitForVisible(sortByDropdown);
	}

	public void selectDisplay(String option) {
		wLib.waitForVisible(displayDropdown);
		new Select(displayDropdown).selectByVisibleText(option);
		wLib.waitForUrlContains("pagesize=");
		wLib.waitForVisible(displayDropdown);
	}

	public void selectViewAs(String option) {
		wLib.waitForVisible(viewAsDropdown);
		new Select(viewAsDropdown).selectByVisibleText(option);
		wLib.waitForUrlContains("viewmode=");
		wLib.waitForVisible(viewAsDropdown);
	}

	public void clickFirstAddToCart() {
		wLib.waitForClickable(firstAddToCartBtn);
		firstAddToCartBtn.click();
	}
}
