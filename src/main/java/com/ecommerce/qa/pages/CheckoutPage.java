package com.ecommerce.qa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.ecommerce.qa.base.BasePage;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

public class CheckoutPage extends BasePage {

//	Page Factory - OR

	@FindBy(xpath = "//ol[@class='breadcrumb']//li[text()='Checkout']")
	WebElement checkoutBreadcrumb;

	@FindBy(xpath = "//h2[text()='Address Details']")
	WebElement addressDetailsHeading;

	@FindBy(xpath = "//h2[text()='Review Your Order']")
	WebElement reviewOrderHeading;

	@FindBy(id = "address_delivery")
	WebElement deliveryAddress;

	@FindBy(id = "address_invoice")
	WebElement billingAddress;

	// product rows in the order review table (one row per product)
	@FindBy(css = "tr[id^='product-']")
	List<WebElement> orderRows;

	// the last .cart_total_price on the page is the "Total Amount" row
	@FindBy(xpath = "(//p[@class='cart_total_price'])[last()]")
	WebElement totalAmount;

	@FindBy(css = "textarea[name='message']")
	WebElement commentBox;

	@FindBy(css = "a.check_out")
	WebElement placeOrderBtn;

//	Actions

	public String getCheckoutPageUrl() {
		return driver.getCurrentUrl();
	}

	public String getCheckoutPageHeading() {
		WaitUtil.waitForVisible(driver, checkoutBreadcrumb);
		return checkoutBreadcrumb.getText();
	}

	public boolean isAddressDetailsDisplayed() {
		return WaitUtil.isElementVisible(driver, addressDetailsHeading);
	}

	public boolean isReviewOrderDisplayed() {
		return WaitUtil.isElementVisible(driver, reviewOrderHeading);
	}

	public String getDeliveryAddressText() {
		return deliveryAddress.getText();
	}

	public String getBillingAddressText() {
		return billingAddress.getText();
	}

	public int getProductCount() {
		return orderRows.size();
	}

	public WebElement getRow(String productName) {
		for (WebElement row : orderRows) {
			String name = row.findElement(By.cssSelector(".cart_description a")).getText().trim();
			if (name.equals(productName)) {
				return row;
			}
		}
		throw new NoSuchElementException("Product not in order review: " + productName);
	}

	public boolean isProductInOrder(String productName) {
		for (WebElement row : orderRows) {
			if (row.findElement(By.cssSelector(".cart_description a")).getText().trim().equals(productName)) {
				return true;
			}
		}
		return false;
	}

	public String getPrice(String productName) {
		return getRow(productName).findElement(By.cssSelector(".cart_price p")).getText();
	}

	public String getQuantity(String productName) {
		return getRow(productName).findElement(By.cssSelector(".cart_quantity button")).getText();
	}

	public String getTotal(String productName) {
		return getRow(productName).findElement(By.cssSelector(".cart_total p")).getText();
	}

	public String getTotalAmount() {
		return totalAmount.getText();
	}

	public static int parsePrice(String text) {
		return Integer.parseInt(text.replaceAll("[^0-9]", ""));
	}

	public void enterComment(String comment) {
		commentBox.clear();
		commentBox.sendKeys(comment);
	}

	public String getComment() {
		return commentBox.getAttribute("value");
	}

	public boolean isPlaceOrderDisplayed() {
		return WaitUtil.isElementVisible(driver, placeOrderBtn);
	}

	public PaymentPage clickPlaceOrder() {
		ClickUtil.safeClick(driver, placeOrderBtn);
		return new PaymentPage();
	}

}