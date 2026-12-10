package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.ScrollUtil;
import com.ecommerce.qa.util.WaitUtil;

public class HomePage extends TestBase {

//	Page Factory - OR

	@FindBy(xpath = "//img[@src='/static/images/home/logo.png']")
	WebElement automationExerciseLogo;

	@FindBy(css = "a[href='/']")
	WebElement homeNavLink;

	@FindBy(css = "a[href='/products']")
	WebElement productsNavLink;

	@FindBy(css = "a[href='/view_cart']")
	WebElement viewCartNavLink;

	@FindBy(css = "a[href='/login']")
	WebElement signUp_LoginNavLink;

	@FindBy(css = "a[href='/contact_us']")
	WebElement contactUsNavLink;

	@FindBy(xpath = "//div[@class='left-sidebar']//h2[text()='Category']")
	WebElement category;

	@FindBy(xpath = "//div[@class='brands_products']//h2[text()='Brands']")
	WebElement brands;

	@FindBy(css = "div.features_items > h2.title")
	WebElement featuresItems;

	@FindBy(xpath = "//div[@class='single-widget']//h2[text()='Subscription']")
	WebElement subscriptionAtFooter;

	@FindBy(id = "scrollUp")
	WebElement scrollUpArrow;
	
	@FindBy(xpath = "//a[contains(.,'Logged in as')]/b")
	WebElement loggedInUsername;
	
	@FindBy(css = "a[href='/logout']")
	WebElement logout;

	@FindBy(css = "a[href='/delete_account']")
	WebElement delete_account;

//	Initialization
	public HomePage() {
		PageFactory.initElements(driver, this);
	}

//	Actions:

	public String validHomePageTitle() {
		return driver.getTitle();
	}

	public String validHomePageUrl() {
		return driver.getCurrentUrl();
	}
	
	public void clickSignup_LoginLink() {
		ClickUtil.safeClick(driver, signUp_LoginNavLink);
	}
	

	// isDisplayed checks: each returns true/false
	public boolean isLogoDisplayed() {
		return WaitUtil.isElementVisible(driver, automationExerciseLogo);
	}

	public boolean isHomeNavDisplayed() {
		return WaitUtil.isElementVisible(driver, homeNavLink);
	}

	public boolean isProductsNavDisplayed() {
		return WaitUtil.isElementVisible(driver, productsNavLink);
	}

	public boolean isCartNavDisplayed() {
		return WaitUtil.isElementVisible(driver, viewCartNavLink);
	}

	public boolean isSignup_LoginNavDisplayed() {
		return WaitUtil.isElementVisible(driver, signUp_LoginNavLink);
	}

	public boolean isContactUsNavDisplayed() {
		return WaitUtil.isElementVisible(driver, contactUsNavLink);
	}

	public boolean isCategoryDisplayed() {
		return WaitUtil.isElementVisible(driver, category);
	}

	public boolean isBrandsDisplayed() {
		return WaitUtil.isElementVisible(driver, brands);
	}

	public boolean isFeaturesItemsDisplayed() {
		return WaitUtil.isElementVisible(driver, featuresItems);
	}

	public boolean isSubscriptionDisplayed() {
		ScrollUtil.scrollToElement(driver, subscriptionAtFooter);
		return WaitUtil.isElementVisible(driver, subscriptionAtFooter);
	}

	public boolean isScrollUpArrowDisplayed() {
		ScrollUtil.scrollToBottom(driver);
		return WaitUtil.isElementVisible(driver, scrollUpArrow);
	}

//    isDisplayed() checks for Login elements
	public boolean isLogoutDisplayed() {
		return WaitUtil.isElementVisible(driver, logout);
	}

	public boolean isDeleteAccountDisplayed() {
		return WaitUtil.isElementVisible(driver, delete_account);
	}
	
	public String getLoggedInUsername() {
		WaitUtil.waitForVisible(driver, loggedInUsername);
		return loggedInUsername.getText();
	}
	
//	Go to ProductsPage
	public ProductsPage clickProducts() {
		ClickUtil.safeClick(driver, productsNavLink);
		return new ProductsPage();
	}

}
