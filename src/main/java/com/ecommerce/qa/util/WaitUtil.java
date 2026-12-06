package com.ecommerce.qa.util;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtil {
	
	public static final int TIMEOUT = 10;

	public static void waitForVisible(WebDriver driver, WebElement element) {
		new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.visibilityOf(element));
	}

	public static void waitForClickable(WebDriver driver, WebElement element) {
		new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT)).until(ExpectedConditions.elementToBeClickable(element));
	}

	// Returns true/false instead of throwing, so a test can assert on it
	public static boolean isElementVisible(WebDriver driver, WebElement element) {
		try {
			waitForVisible(driver, element);
			return true;
		} catch (TimeoutException e) {
			return false;
		}
	}

}