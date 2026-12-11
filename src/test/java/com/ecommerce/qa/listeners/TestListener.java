package com.ecommerce.qa.listeners;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.IConfigurationListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.ecommerce.qa.base.TestBase;

public class TestListener implements ITestListener, IConfigurationListener {
	
	@Override
	public void onTestFailure(ITestResult result) {
		captureScreenshot(result);
	}
	
	@Override 
	public void onConfigurationFailure(ITestResult result) {
		captureScreenshot(result);
	}
	
	private void captureScreenshot(ITestResult result) {
		WebDriver driver = TestBase.driver;
		if(driver==null) {
			return;
		}
		try {
			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
			Path destination = Paths.get("screenshots", result.getName() + "_" + time + ".png");
			Files.createDirectories(destination.getParent());
			Files.copy(source.toPath(), destination);
			System.out.println("Failed: " + result.getName() + " | URL: " + driver.getCurrentUrl() + " | Screenshot: " + destination);
		} catch (Exception e) {
			System.out.println("Could not capture screenshot: " + e.getMessage());
		}
		
	}

}
