package com.ecommerce.qa.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.ProductsPage;
import com.ecommerce.qa.pages.ViewProductDetailsPage;

public class ViewProductDetailsPageTest extends TestBase{
	
	ViewProductDetailsPage viewProductDetailsPage;
	ProductsPage productsPage;
	HomePage homePage;
	String productName;
	
	public ViewProductDetailsPageTest() {
		super();
	}
	
	@BeforeMethod
	public void setup() {
		Initialization();
		homePage = new HomePage();
		productsPage = homePage.clickProducts();
		productName = prop.getProperty("search.product");
		productsPage.searchFor(productName);
		viewProductDetailsPage = productsPage.clickViewProduct(productName);
	}
	
	@Test
	public void productDetailsTest() {
		SoftAssert soft = new SoftAssert();
		soft.assertEquals(viewProductDetailsPage.getProductName(), productName);
		soft.assertTrue(viewProductDetailsPage.isCategoryDisplayed(), "Category not displayed");
		soft.assertTrue(viewProductDetailsPage.isPriceDisplayed(), "Price not displayed");
		soft.assertTrue(viewProductDetailsPage.isAvailabilityDisplayed(), "Availability not displayed");
		soft.assertTrue(viewProductDetailsPage.isConditionDisplayed(), "Condition not displayed");
		soft.assertTrue(viewProductDetailsPage.isBrandDisplayed(), "Brand not displayed");
		soft.assertAll();
	}
	
	@Test
	public void addToCartTest() {
		viewProductDetailsPage.setQuantity("2");
		viewProductDetailsPage.clickAddToCart();
		Assert.assertTrue(viewProductDetailsPage.isAddedModalDisplayed(), "Added Modal not displayed");
	}
	
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}

}
