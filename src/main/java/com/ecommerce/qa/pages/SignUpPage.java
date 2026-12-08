package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

public class SignUpPage extends TestBase {

//	Page Factory - OR

	@FindBy(xpath = "//h2[contains(.,'New User Signup')]")
	WebElement signupHeading;

	@FindBy(css = "input[data-qa='signup-name']")
	WebElement signupName;

	@FindBy(css = "input[data-qa='signup-email']")
	WebElement signupEmail;

	@FindBy(css = "button[data-qa='signup-button']")
	WebElement signupButton;
	
	@FindBy(xpath = "//p[text()='Email Address already exist!']")
	WebElement emailExistsError;
	

//	Initializing the Page Objects 
	public SignUpPage() {
		PageFactory.initElements(driver, this);
	}

//	Actions: 
	public boolean validSignUpPageHeading() {
		 return WaitUtil.isElementVisible(driver, signupHeading);
	}

	public AccountInfoPage signup(String name, String email) {
		signupName.sendKeys(name);
		signupEmail.sendKeys(email);
		ClickUtil.safeClick(driver, signupButton);  

		return new AccountInfoPage();
	}
	
	public boolean isEmailExistsErrorDisplayed() {
	    return WaitUtil.isElementVisible(driver, emailExistsError);
	}
	
}