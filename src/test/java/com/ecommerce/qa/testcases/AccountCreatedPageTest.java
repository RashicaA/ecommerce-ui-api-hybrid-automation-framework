package com.ecommerce.qa.testcases;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.AccountCreatedPage;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.util.SetupFlowUtil;

public class AccountCreatedPageTest extends TestBase{
	
	HomePage homePage;
	AccountCreatedPage accountcreatedPage;
	
	
	public AccountCreatedPageTest() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		Initialization();
		accountcreatedPage = new SetupFlowUtil().createAccount();
	}
	
	@Test
	public void continuedLogsinUserTest() {
		homePage = accountcreatedPage.clickContinue();
		
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(homePage.getLoggedInUsername(), prop.getProperty("signup.username"));
		soft.assertTrue(homePage.isLogoutDisplayed(), "Logout not displayed after account creation");
		soft.assertTrue(homePage.isDeleteAccountDisplayed(), "Delete Account not displayed after account creation");
		
		soft.assertAll();
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}

}
