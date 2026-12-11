package com.ecommerce.qa.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

public class ProductsPage extends TestBase{

	
//	Page Factory - OR
	
	@FindBy(xpath = "//h2[normalize-space()='All Products']")
	WebElement allProductsHeading;
	
	@FindBy(css = ".features_items .productinfo p")
	List<WebElement> productNames; 
	
	@FindBy(id= "search_product")
	WebElement searchProduct;
	
	@FindBy(id= "submit_search")
	WebElement searchBtn;
	
	@FindBy(xpath= "//h2[normalize-space()='Searched Products']")
	WebElement searchedProductsHeading;
	
	@FindBy(xpath = "//div[@class='left-sidebar']//h2[text()='Category']")
	WebElement category;

	@FindBy(xpath = "//div[@class='brands_products']//h2[text()='Brands']")
	WebElement brands;
	
    
//	Initialization
	public ProductsPage() {
		PageFactory.initElements(driver, this);
	}
	
//	Actions:
	public boolean isAllProductsHeadingDisplayed () {
		return WaitUtil.isElementVisible(driver, allProductsHeading);
	}
	
	public int getProductCount() {
		WaitUtil.waitForVisible(driver, allProductsHeading);
		return productNames.size();
	}
	
	public void searchFor (String searchValue) {
		WaitUtil.waitForVisible(driver, searchProduct);
		searchProduct.sendKeys(searchValue);
		ClickUtil.safeClick(driver, searchBtn);
	}
	
	public boolean isSearchedProductsHeadingDisplayed() {
		return WaitUtil.isElementVisible(driver, searchedProductsHeading);
	}
	
	public List<String> getProductNames() {
		List<String> names = new ArrayList<>();
		for(WebElement e : productNames) {
			names.add(e.getText());
		}
		return names;
	}
	
	public ViewProductDetailsPage clickViewProduct(String searchValue) {
			
		WebElement viewLink = driver.findElement(By.xpath("//div[@class='features_items']//p[normalize-space()='" + searchValue + "']" + "/ancestor::div[@class='product-image-wrapper']//a[contains(@href,'/product_details')]"));
		ClickUtil.safeClick(driver, viewLink);
		return new ViewProductDetailsPage();
			
	}
	
	
}
