package com.ecommerce.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.driver.DriverFactory;
import com.ecommerce.qa.model.User;
import com.ecommerce.qa.pages.CartPage;
import com.ecommerce.qa.pages.CheckoutPage;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.PaymentPage;
import com.ecommerce.qa.pages.ProductsPage;
import com.ecommerce.qa.pages.ViewProductDetailsPage;
import com.ecommerce.qa.util.SetupFlowUtil;
import com.ecommerce.qa.util.UserFactory;

public class PaymentPageTest extends BaseTest {

	PaymentPage paymentPage;
	HomePage homePage;
	ProductsPage productsPage;
	ViewProductDetailsPage viewProductDetailsPage;
	CartPage cartPage;
	CheckoutPage checkoutPage;
	User user;

	@BeforeClass
	public void createAccountOnce() {
		try {
			DriverFactory.initDriver();
			openApp();
			user = UserFactory.newSignupUser();
			SetupFlowUtil.createAccountAndGoToHome(user);
		} finally {
			DriverFactory.quitDriver();
		}
	}

	
	@BeforeMethod
	public void goToCheckout() {
		homePage = SetupFlowUtil.login(user);
		productsPage = homePage.clickProductsNav();
		viewProductDetailsPage = productsPage.clickViewProduct(ConfigReader.get("search.product"));
		viewProductDetailsPage.clickAddToCart();
		cartPage = viewProductDetailsPage.clickViewCart();
		checkoutPage = cartPage.clickProceedToCheckoutLoggedIn();
		paymentPage = checkoutPage.clickPlaceOrder();
	}

	@Test
	public void paymentPageUrlTest() {
		String url = paymentPage.getPaymentPageUrl();
		Assert.assertEquals(url, ConfigReader.get("url") + "payment");
	}

	@Test
	public void paymentPageHeadingTest() {
		String heading = paymentPage.getPaymentPageHeading();
		Assert.assertEquals(heading, "Payment");
	}

	@Test
	public void paymentPageFieldsDisplayedTest() {
		SoftAssert soft = new SoftAssert();

		soft.assertTrue(paymentPage.isPaymentHeadingDisplayed(), "Payment heading not displayed");
		soft.assertTrue(paymentPage.isNameOnCardDisplayed(), "Name-on-card field not displayed");
		soft.assertTrue(paymentPage.isCardNumberDisplayed(), "Card number field not displayed");
		soft.assertTrue(paymentPage.isCvcDisplayed(), "Cvc not displayed");
		soft.assertTrue(paymentPage.isExpiryMonthDisplayed(), "Expiry month not displayed");
		soft.assertTrue(paymentPage.isExpiryYearDisplayed(), "Expiry year not displayed");
		soft.assertTrue(paymentPage.isPayBtnDisplayed(), "Pay and confirm order button not displayed");

		soft.assertAll();

	}

	
	@AfterMethod
	public void cleanCart() {
		getDriver().get(ConfigReader.get("url") + "view_cart");
		new CartPage().clearCart();
	}

}
