package com.ecommerce.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.AccountCreatedPage;
import com.ecommerce.qa.pages.AccountInfoPage;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.SignUpPage;
import com.ecommerce.qa.util.DataUtil;

public class AccountInfoPageTest extends TestBase {

	HomePage homePage;
	SignUpPage signupPage;
	AccountInfoPage accountinfoPage;
    String email;
    
	public AccountInfoPageTest() {
		super();
	}

	@BeforeMethod
	public void setup() {
		Initialization();
		homePage = new HomePage();
		homePage.clickSignup_LoginLink();
		signupPage = new SignUpPage();
		email = DataUtil.generateEmail();
		accountinfoPage = signupPage.signup(prop.getProperty("signup.username"), email);
	}

	@Test
	public void accountInfoHeadingTest() {
		Assert.assertTrue(accountinfoPage.validEnterAccountInfoHeading(),
				"Enter Account Information heading not visible");
	}
	
	@Test
	public void prefilledDetailsTest() {
		Assert.assertEquals(accountinfoPage.getPrefilledName(), prop.getProperty("signup.username"));
		Assert.assertEquals(accountinfoPage.getPrefilledEmail(), email);
	}

	@Test
	public void accountCreatedTest() {
		AccountCreatedPage accountcreatedPage = accountinfoPage.fillAccountDetails(prop.getProperty("signup.password"),
				prop.getProperty("signup.dob.day"), prop.getProperty("signup.dob.month"),
				prop.getProperty("signup.dob.year"), prop.getProperty("signup.firstname"),
				prop.getProperty("signup.lastname"), prop.getProperty("signup.company"),
				prop.getProperty("signup.address1"), prop.getProperty("signup.address2"),
				prop.getProperty("signup.country"), prop.getProperty("signup.state"), prop.getProperty("signup.city"),
				prop.getProperty("signup.zipcode"), prop.getProperty("signup.mobile_number"));
		Assert.assertTrue(accountcreatedPage.validAccountCreatedHeading(), "Account Created Heading not displayed");
	}

	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
