package com.ecom.demowebshop.genericutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	protected WebDriver driver;
	protected FileUtility fLib = new FileUtility();
	protected Excelutility eLib = new Excelutility();

	@BeforeClass(alwaysRun = true)
	public void configBc() throws Throwable {
		String browser = fLib.getDataFromPropertiesFile("browser");
		String url = fLib.getDataFromPropertiesFile("url");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			throw new IllegalArgumentException("Unsupported browser in properties file: " + browser);
		}

		UtilityClassObject.setDriver(driver);
		driver.manage().window().maximize();
		driver.get(url);
	}

	@AfterClass(alwaysRun = true)
	public void configAc() {
		if (driver != null) {
			driver.quit();
		}
	}
}
