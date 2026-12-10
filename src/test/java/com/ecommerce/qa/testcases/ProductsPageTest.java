package com.ecommerce.qa.testcases;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.ProductsPage;

public class ProductsPageTest extends TestBase {
	
	ProductsPage productsPage;
	HomePage homePage;
	
	public ProductsPageTest() {
		super();
	}

	@BeforeMethod
	public void setup() {
		Initialization();
		homePage =  new HomePage();
		productsPage = homePage.clickProducts();
	}
	
	@Test
	public void allProductsHeadingTest() {
		Assert.assertTrue(productsPage.isAllProductsHeadingDisplayed(), "All Products Heading not displayed");
	}
	
	@Test
	public void productListLoadsTest() {
		Assert.assertTrue(productsPage.getProductCount() > 1, "Expected more than one product");
	}
	
	@Test
	public void searchProductTest() {
		String searchValue = prop.getProperty("search.product");
		productsPage.searchFor(searchValue);
		Assert.assertTrue(productsPage.isSearchedProductsHeadingDisplayed(), "Searched Products heading not displayed");
		
		List<String> names = productsPage.getProductNames();
		Assert.assertFalse(names.isEmpty(), "No search results");
		Assert.assertTrue(names.stream().anyMatch(n -> n.equalsIgnoreCase(searchValue)), "Searched product not found in results: " + names);
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
}
