package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.ecommerce.qa.base.BasePage;
import com.ecommerce.qa.model.PaymentCard;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

public class PaymentPage extends BasePage {

//	Page Factory - OR

	@FindBy(css = "ol.breadcrumb>li.active")
	WebElement paymentHeading;

	@FindBy(css = "input[data-qa='name-on-card']")
	WebElement nameOnCard;

	@FindBy(css = "input[data-qa='card-number']")
	WebElement cardNumber;

	@FindBy(css = "input[data-qa='cvc']")
	WebElement cvc;

	@FindBy(css = "input[data-qa='expiry-month']")
	WebElement expiryMonth;

	@FindBy(css = "input[data-qa='expiry-year']")
	WebElement expiryYear;

	@FindBy(css = "button[data-qa='pay-button']")
	WebElement payButton;

//	Actions

	public String getPaymentPageUrl() {
		return driver.getCurrentUrl();
	}

	public String getPaymentPageHeading() {
		WaitUtil.waitForVisible(driver, paymentHeading);
		return paymentHeading.getText();
	}

	public boolean isPaymentHeadingDisplayed() {
		return WaitUtil.isElementVisible(driver, paymentHeading);
	}

	public boolean isNameOnCardDisplayed() {
		return WaitUtil.isElementVisible(driver, nameOnCard);
	}

	public boolean isCardNumberDisplayed() {
		return WaitUtil.isElementVisible(driver, cardNumber);
	}

	public boolean isCvcDisplayed() {
		return WaitUtil.isElementVisible(driver, cvc);
	}

	public boolean isExpiryMonthDisplayed() {
		return WaitUtil.isElementVisible(driver, expiryMonth);
	}

	public boolean isExpiryYearDisplayed() {
		return WaitUtil.isElementVisible(driver, expiryYear);
	}

	public boolean isPayBtnDisplayed() {
		return WaitUtil.isElementVisible(driver, payButton);
	}

	public void fillPaymentDetails(PaymentCard card) {

		nameOnCard.sendKeys(card.getNameOnCard());
		cardNumber.sendKeys(card.getCardNumber());
		cvc.sendKeys(card.getCvc());
		expiryMonth.sendKeys(card.getExpiryMonth());
		expiryYear.sendKeys(card.getExpiryYear());

	}

	public OrderConfirmationPage clickPayBtn() {
		ClickUtil.safeClick(driver, payButton);
		return new OrderConfirmationPage();
	}

}
