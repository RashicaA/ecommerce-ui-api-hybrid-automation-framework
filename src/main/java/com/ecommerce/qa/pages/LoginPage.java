package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.qa.base.TestBase;

public class LoginPage extends TestBase {

//	Page Factory - OR

	@FindBy(css = "input[data-qa='login-email']")
	WebElement email;

	@FindBy(name = "password")
	WebElement password;

	@FindBy(xpath = "//button[@data-qa='login-button']")
	WebElement loginBtn;

//	Initializing the Page Objects
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

//	Actions:
	public String validLoginPageTitle() {
		return driver.getTitle();
	}

	public HomePage login(String mailaddress, String pwd) {
		email.sendKeys(mailaddress);
		password.sendKeys(pwd);
		loginBtn.click();

		return new HomePage();
	}
	
}
