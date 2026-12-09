package com.ecommerce.qa.pages;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.WaitUtil;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;

public class AccountCreatedPage extends TestBase {
    
//	Page Factory-OR
	
	@FindBy(css = "h2[data-qa='account-created']")
	WebElement accountCreated;

	
//	Initialization:
	public AccountCreatedPage() {
		PageFactory.initElements(driver, this);
	}
//  Actions:
    
	public boolean validAccountCreatedHeading() {
		return WaitUtil.isElementVisible(driver, accountCreated);
	}
	
	
}