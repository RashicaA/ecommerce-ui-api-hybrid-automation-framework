package com.ecommerce.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.AccountInfoPage;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.SignUpPage;
import com.ecommerce.qa.util.DataUtil;

public class SignUpPageTest extends TestBase{
	
	
	SignUpPage signupPage;
    AccountInfoPage accountInfoPage;
    HomePage homePage;
    
    public SignUpPageTest() {
    	super();
    }
    
    @BeforeMethod
	public void setUp() {
		Initialization();
		homePage = new HomePage();
		homePage.clickSignup_LoginLink();
		signupPage = new SignUpPage();

	}
	
    @Test(priority = 1)
	public void signupPageHeadingTest() {
		Assert.assertTrue(signupPage.validSignUpPageHeading(), "New User Signup! not displayed");
	}
    
    @Test(priority =2)
    public void duplicateEmailExpectedErrorTest() {
    	signupPage.signup(prop.getProperty("signup.username"), prop.getProperty("existing.email"));
    	Assert.assertTrue(signupPage.isEmailExistsErrorDisplayed(), "Email already exists error not displayed");
    }
    
	@Test(priority = 3)
	public void signupTest() {
		String email = DataUtil.generateEmail();
		accountInfoPage = signupPage.signup(prop.getProperty("signup.username"), email);
		Assert.assertTrue(accountInfoPage.validEnterAccountInfoHeading(), "Enter Account Information Heading not displayed");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
	        driver.quit();
	    }
	}

}
