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
import com.ecommerce.qa.model.PaymentCard;
import com.ecommerce.qa.model.User;
import com.ecommerce.qa.pages.CartPage;
import com.ecommerce.qa.pages.CheckoutPage;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.OrderConfirmationPage;
import com.ecommerce.qa.pages.PaymentPage;
import com.ecommerce.qa.pages.ProductsPage;
import com.ecommerce.qa.pages.ViewProductDetailsPage;
import com.ecommerce.qa.util.SetupFlowUtil;
import com.ecommerce.qa.util.TestDataReader;
import com.ecommerce.qa.util.UserFactory;

public class OrderConfirmationPageTest extends BaseTest {

	OrderConfirmationPage orderConfirmationPage;
	PaymentPage paymentPage;
	HomePage homePage;
	ProductsPage productsPage;
	ViewProductDetailsPage viewProductDetailsPage;
	CartPage cartPage;
	CheckoutPage checkoutPage;
	User user;
	PaymentCard card;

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
		card = TestDataReader.read("payment-card.json", PaymentCard.class);
		paymentPage.fillPaymentDetails(card);
		orderConfirmationPage = paymentPage.clickPayBtn();

	}

	@Test
	public void orderConfirmationPageUrlTest() {
		String url = orderConfirmationPage.getOrderConfirmationPageUrl();
		Assert.assertTrue(url.contains("payment_done/"), "Unexpected URL: " + url);
	}

	@Test
	public void orderConfirmationPageHeadingTest() {
		String heading = orderConfirmationPage.getOrderConfirmationPageHeading();
		Assert.assertTrue(heading.equalsIgnoreCase("Order Placed!"), "Unexpected heading: " + heading);
	}

	@Test
	public void orderConfirmationElementsDisplayedTest() {

		SoftAssert soft = new SoftAssert();

		soft.assertTrue(orderConfirmationPage.isOrderPlacedHeadingVisible(), "Order Placed! heading not displayed");
		soft.assertTrue(orderConfirmationPage.isDownloadInvoiceBtnVisible(), "Download invoice button not displayed");

		soft.assertAll();

	}

	@Test
	public void confirmationMessageTest() {
		String msg = orderConfirmationPage.getConfirmationMsg();
		Assert.assertEquals(msg, "Congratulations! Your order has been confirmed!");
	}

	@Test
	public void returnToHomepageTest() {
		homePage = orderConfirmationPage.clickContinueBtn();
		Assert.assertEquals(homePage.getHomePageUrl(), ConfigReader.get("url"));
	}

	
	@AfterMethod
	public void cleanCart() {
		getDriver().get(ConfigReader.get("url") + "view_cart");
		new CartPage().clearCart();
	}
	
}
