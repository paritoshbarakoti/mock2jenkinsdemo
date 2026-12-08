package com.ecom.demowebshop.genericutility;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerImpClass implements ITestListener {
	ExtentReports report;

	@Override
	public void onStart(ITestContext context) {
		String time = new SimpleDateFormat("yyyy-MM-dd_").format(new Date());
		ExtentSparkReporter spark = new ExtentSparkReporter("./reports/report_" + time + ".html");
		spark.config().setDocumentTitle("DemoWebShop Automation");
		spark.config().setReportName("DemoWebShop Test Report");
		spark.config().setTheme(Theme.DARK);
		report = new ExtentReports();
		report.attachReporter(spark);
	}

	@Override
	public void onTestStart(ITestResult result) {
	    ExtentTest test = report.createTest(result.getMethod().getMethodName());
	    UtilityClassObject.setTest(test);
	}
	

	@Override
	public void onTestSuccess(ITestResult result) {
		UtilityClassObject.getTest().log(Status.PASS, result.getMethod().getMethodName() + " passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ExtentTest test = UtilityClassObject.getTest();
		test.log(Status.FAIL, result.getThrowable());
		WebDriver driver = UtilityClassObject.getDriver();
		if (driver != null) {
			String base64 = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(base64, result.getMethod().getMethodName());
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		UtilityClassObject.getTest().log(Status.SKIP, "Skipped: " + result.getMethod().getMethodName());
	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}
}
