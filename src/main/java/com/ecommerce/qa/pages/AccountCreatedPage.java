package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;

public class AccountCreatedPage extends TestBase {
    
//	Page Factory-OR
	
	@FindBy(css = "h2[data-qa='account-created']")
	WebElement accountCreated;
    
	@FindBy(css = "a[data-qa='continue-button']")
	WebElement continueBtn;
	
//	Initialization:
	public AccountCreatedPage() {
		PageFactory.initElements(driver, this);
	}
//  Actions:
    
	public boolean validAccountCreatedHeading() {
		return WaitUtil.isElementVisible(driver, accountCreated);
	}
	
	public HomePage clickContinue() {
		ClickUtil.safeClick(driver, continueBtn);
		return new HomePage();
	}
	
}