package com.ecommerce.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.HomePage;

public class HomePageTest extends TestBase {

	HomePage homePage;

	public HomePageTest() {
		super();
	}

	@BeforeMethod
	public void setUp() {
		Initialization();
		homePage = new HomePage();
	}

	@Test(priority = 1)
	public void homePageTitleTest() {
		String title = homePage.validHomePageTitle();
		Assert.assertEquals(title, "Automation Exercise");
	}

	@Test(priority = 2)
	public void homePageUrlTest() {
		String title = homePage.validHomePageUrl();
		Assert.assertEquals(title, "https://automationexercise.com/");
	}

	@Test(priority = 3)
	public void homePageElementsAreDisplayedTest() {
		SoftAssert soft = new SoftAssert();

		soft.assertTrue(homePage.isLogoDisplayed(), "Logo not displayed");
		soft.assertTrue(homePage.isHomeNavDisplayed(), "Home link not displayed");
		soft.assertTrue(homePage.isProductsNavDisplayed(), "Products link not displayed");
		soft.assertTrue(homePage.isCartNavDisplayed(), "Cart link not displayed");
		soft.assertTrue(homePage.isSignup_LoginNavDisplayed(), "Signup/Login link not displayed");
		soft.assertTrue(homePage.isContactUsNavDisplayed(), "Contact Us link not displayed");
		soft.assertTrue(homePage.isCategoryDisplayed(), "Category section not displayed");
		soft.assertTrue(homePage.isBrandsDisplayed(), "Brands section not displayed");
		soft.assertTrue(homePage.isFeaturesItemsDisplayed(), "Features Items heading not displayed");
		soft.assertTrue(homePage.isSubscriptionDisplayed(), "Subscription section not displayed");
		soft.assertTrue(homePage.isScrollUpArrowDisplayed(), "Scroll-up arrow not displayed");

		soft.assertAll(); // without this, failures are never reported
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
