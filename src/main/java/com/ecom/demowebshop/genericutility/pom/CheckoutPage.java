package com.ecom.demowebshop.genericutility.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ecom.demowebshop.genericutility.WebDriverUtility;

public class CheckoutPage {
	WebDriver driver;
	WebDriverUtility wLib;

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		this.wLib = new WebDriverUtility(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//select[@id='BillingNewAddress_CountryId']")
	WebElement billingCountry;

	@FindBy(xpath = "//select[@id='BillingNewAddress_StateProvinceId']")
	WebElement billingState;

	@FindBy(xpath = "//input[@id='BillingNewAddress_City']")
	WebElement billingCity;

	@FindBy(xpath = "//input[@id='BillingNewAddress_Address1']")
	WebElement billingAddress1;

	@FindBy(xpath = "//input[@id='BillingNewAddress_ZipPostalCode']")
	WebElement billingZip;

	@FindBy(xpath = "//input[@id='BillingNewAddress_PhoneNumber']")
	WebElement billingPhone;

	@FindBy(xpath = "//input[@onclick='Billing.save()']")
	WebElement billingContinueBtn;

	@FindBy(xpath = "//input[@id='PickUpInStore']")
	WebElement pickUpInStoreCheckbox;

	@FindBy(xpath = "//input[@onclick='Shipping.save()']")
	WebElement shippingContinueBtn;

	@FindBy(xpath = "//input[@id='paymentmethod_1']")
	WebElement paymentMethodRadio;

	@FindBy(xpath = "//input[@class='button-1 payment-method-next-step-button']")
	WebElement paymentMethodContinueBtn;

	@FindBy(xpath = "//input[@class='button-1 payment-info-next-step-button']")
	WebElement paymentInfoContinueBtn;

	@FindBy(xpath = "//input[@value='Confirm']")
	WebElement confirmBtn;

	@FindBy(xpath = "//input[@onclick=\"setLocation('/')\"]")
	WebElement successContinueBtn;

	public void fillBillingAddressAndContinue(String country, String state, String city, String address1, String zip,
			String phone) {
		wLib.waitForClickable(billingContinueBtn);
		if (billingCity.isDisplayed()) {
			new Select(billingCountry).selectByVisibleText(country);
			wLib.waitForTextInElement(billingState, state);
			new Select(billingState).selectByVisibleText(state);
			billingCity.sendKeys(city);
			billingAddress1.sendKeys(address1);
			billingZip.sendKeys(zip);
			billingPhone.sendKeys(phone);
		}
		billingContinueBtn.click();
	}

	public void selectPickUpInStoreAndContinue() {
		wLib.waitForClickable(pickUpInStoreCheckbox);
		pickUpInStoreCheckbox.click();
		shippingContinueBtn.click();
	}

	public void selectPaymentMethodAndContinue() {
		wLib.waitForClickable(paymentMethodRadio);
		paymentMethodRadio.click();
		paymentMethodContinueBtn.click();
	}

	public void continuePaymentInfo() {
		wLib.waitForClickable(paymentInfoContinueBtn);
		paymentInfoContinueBtn.click();
	}

	public void confirmOrder() {
		wLib.waitForClickable(confirmBtn);
		confirmBtn.click();
	}

	public void clickSuccessContinue() {
		wLib.waitForClickable(successContinueBtn);
		successContinueBtn.click();
	}
}
