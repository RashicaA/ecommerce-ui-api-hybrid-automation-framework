package com.ecommerce.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.LoginPage;

public class LoginPageTest extends TestBase {

	LoginPage loginPage;
	HomePage homePage;

	public LoginPageTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {
		Initialization();
		homePage = new HomePage();
		homePage.clickSignup_LoginLink();
		loginPage = new LoginPage();
	}

	@Test
	public void loginPageTitleTest() {
		String title = loginPage.getLoginPageTitle();
		Assert.assertEquals(title, "Automation Exercise - Signup / Login");
	}

	@Test
	public void loginTest() {
		
		homePage = loginPage.login(prop.getProperty("login.email"), prop.getProperty("login.password"));

		SoftAssert soft = new SoftAssert();

		soft.assertEquals(homePage.getLoggedInUsername(), prop.getProperty("login.username"));
		soft.assertTrue(homePage.isLogoutDisplayed(), "Logout button not displayed");
		soft.assertTrue(homePage.isDeleteAccountDisplayed(), "Delete_Account not displayed");

		soft.assertAll();
	}

	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
		driver.quit();
		}
	}

}
