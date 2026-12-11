package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.WaitUtil;

public class ViewProductDetailsPage extends TestBase{

//	Page Factory - OR
	
	@FindBy(css = "div.product-information h2")
	WebElement selectedProductName;
	
	@FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Category')]")
	WebElement selectedProductCategory;
	
	@FindBy(css = "div.product-information span span")
	WebElement price;
	
	@FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Availability')]")
	WebElement availability;

	@FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Condition')]")
	WebElement condition;

	@FindBy(xpath = "//div[@class='product-information']//p[contains(.,'Brand')]")
	WebElement brand;
	
	@FindBy(id = "quantity")
	WebElement quantity;
	
	@FindBy(css = "button.cart")
	WebElement addToCartBtn;
	
	@FindBy(id = "name")
	WebElement reviewName;
	
	@FindBy(id = "email")
	WebElement reviewEmail;
	
	@FindBy(id = "review")
	WebElement reviewText;
	
	@FindBy(id = "button-review")
	WebElement reviewSubmitBtn;
	
//	Initialization
	public ViewProductDetailsPage() {
		PageFactory.initElements(driver, this);
	}
	
//	Actions:
	
	public String getProductName() {
		WaitUtil.waitForVisible(driver, selectedProductName);
		return selectedProductName.getText();
	}
	
	public boolean isCategoryDisplayed() {
		return WaitUtil.isElementVisible(driver, selectedProductCategory);
	}
	
	public boolean isPriceDisplayed() {
		return WaitUtil.isElementVisible(driver, price);
	}
	
	public boolean isAvailabilityDisplayed() {
		return WaitUtil.isElementVisible(driver, availability);
	}
	
	public boolean isConditionDisplayed() {
		return WaitUtil.isElementVisible(driver, condition);
	}
	
	public boolean isBrandDisplayed() {
		return WaitUtil.isElementVisible(driver, brand);
	}
	

}
