package com.ecommerce.qa.util;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownUtil {

	
	public static void selectByText(WebElement dropdown, String text) {
		new Select(dropdown).selectByVisibleText(text);
	}
	
	public static void selectByValue(WebElement dropdown, String value) {
		new Select(dropdown).selectByValue(value);
	}
}
