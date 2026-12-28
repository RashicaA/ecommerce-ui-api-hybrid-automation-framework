package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.ecommerce.qa.base.BasePage;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

public class OrderConfirmationPage extends BasePage {

//	Page Factory - OR
	
	@FindBy(css = "h2[data-qa='order-placed']")
	WebElement orderPlacedHeading;
	
	@FindBy(xpath = "//section[@id='form']//p[contains(.,'Congratulations')]")
	WebElement confirmationMessage;
	
	@FindBy(css = "a[href*='/download_invoice/']")
	WebElement downloadInvoiceBtn;
	
	@FindBy(css = "a[data-qa='continue-button']")
	WebElement continueBtn;
	
//	Actions
	
	public String getOrderConfirmationPageUrl() {
		return driver.getCurrentUrl();
	}
	
	public String getOrderConfirmationPageHeading() {
	    WaitUtil.waitForVisible(driver, orderPlacedHeading);
	    return orderPlacedHeading.getText();
	}
	
	public boolean isOrderPlacedHeadingVisible() {
		return WaitUtil.isElementVisible(driver, orderPlacedHeading);
	}
	
	public boolean isDownloadInvoiceBtnVisible() {
		return WaitUtil.isElementVisible(driver, downloadInvoiceBtn);
	}
	
	public String getConfirmationMsg() {
	    WaitUtil.waitForVisible(driver, confirmationMessage);
	    return confirmationMessage.getText();
	}
	
	public HomePage clickContinueBtn() {
		ClickUtil.safeClick(driver, continueBtn);
		return new HomePage();
	}
	
	
}
