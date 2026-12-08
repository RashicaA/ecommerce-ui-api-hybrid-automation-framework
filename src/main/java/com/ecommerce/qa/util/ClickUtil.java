package com.ecommerce.qa.util;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ClickUtil {
	
	public static void removeAds(WebDriver driver) {
		((JavascriptExecutor) driver).executeScript("document.querySelectorAll('iframe[id^=aswift], iframe[id^=google_ads], ins.adsbygoogle')"+".forEach(e => e.remove());");
	}
	
	
	public static void safeClick(WebDriver driver, WebElement element) {
		removeAds(driver);
		try {
			WaitUtil.waitForClickable(driver, element);
			element.click();
		} catch (ElementClickInterceptedException e) {
			removeAds(driver);
			WaitUtil.waitForClickable(driver, element);
			element.click();
		}
	}
	
}