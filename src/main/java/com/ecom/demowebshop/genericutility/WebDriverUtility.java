package com.ecom.demowebshop.genericutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	WebDriver driver;
	WebDriverWait wait;

	public WebDriverUtility(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	public void waitForVisible(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void waitForClickable(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void waitForInvisible(WebElement element) {
		wait.until(ExpectedConditions.invisibilityOf(element));
	}

	public void waitForEitherVisible(WebElement first, WebElement second) {
		wait.until(ExpectedConditions.or(ExpectedConditions.visibilityOf(first),
				ExpectedConditions.visibilityOf(second)));
	}

	public void waitForUrlContains(String part) {
		wait.until(ExpectedConditions.urlContains(part));
	}

	public void waitForTextInElement(WebElement element, String text) {
		wait.until(ExpectedConditions.textToBePresentInElement(element, text));
	}
}
