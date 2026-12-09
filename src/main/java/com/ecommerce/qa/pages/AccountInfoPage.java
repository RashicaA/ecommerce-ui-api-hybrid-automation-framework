package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.ClickUtil;
import com.ecommerce.qa.util.WaitUtil;

public class AccountInfoPage extends TestBase {

//	Page Factory - OR

	@FindBy(xpath = "//h2[contains(.,'Enter Account Information')]")
	WebElement enterAccountInfoHeading;

	@FindBy(id= "id_gender1")
	WebElement titleMrRadio;

	@FindBy(css= "input[data-qa='name']")
	WebElement userName;

	@FindBy(css= "input[data-qa='email']")
	WebElement email;

	@FindBy(id= "password")
	WebElement password;

	@FindBy(id= "days")
	WebElement dayDropdown;

	@FindBy(id= "months")
	WebElement monthDropdown;

	@FindBy(id= "years")
	WebElement yearDropdown;

	@FindBy(id = "newsletter")
	WebElement newsletterCheckbox;

	@FindBy(id = "optin")
	WebElement receiveOffersCheckbox;

	@FindBy(id= "first_name")
	WebElement firstName;

	@FindBy(id= "last_name")
	WebElement lastName;

	@FindBy(id= "company")
	WebElement company;
	
	@FindBy(id= "address1")
	WebElement addressLine1;
	
	@FindBy(id= "address2")
	WebElement addressLine2;
	
	@FindBy(id= "country")
	WebElement countryName;

	@FindBy(id= "state")
	WebElement stateName;
	
	@FindBy(id= "city")
	WebElement cityName;
	
	@FindBy(id= "zipcode")
	WebElement zipcode;
	
	@FindBy(id= "mobile_number")
	WebElement mobileNumber;
	
	@FindBy(css= "button[data-qa='create-account']")
	WebElement createAccountBtn;
	
//	Initialization
	public AccountInfoPage() {
		PageFactory.initElements(driver, this);
	}
	
//	Actions:
	
	public boolean validEnterAccountInfoHeading() {
		return WaitUtil.isElementVisible(driver, enterAccountInfoHeading);
	}
	
	public String getPrefilledName() {
		WaitUtil.waitForVisible(driver, userName);
		return userName.getAttribute("value");
	}
	
	public String getPrefilledEmail() {
		WaitUtil.waitForVisible(driver, email);
		return email.getAttribute("value");
	}
	
	public AccountCreatedPage fillAccountDetails(String pwd, String dayValue, String monthValue, String yearValue, String _firstname, String _lastname, String _company, String address_line1, String address_line2, String country, String state, String city, String _zipcode, String mobile_num) {
		
		ClickUtil.safeClick(driver, titleMrRadio);
		password.sendKeys(pwd);
		
		new Select(dayDropdown).selectByValue(dayValue);
		new Select(monthDropdown).selectByVisibleText(monthValue);
		new Select(yearDropdown).selectByVisibleText(yearValue);
		
		ClickUtil.safeClick(driver, newsletterCheckbox);
		ClickUtil.safeClick(driver, receiveOffersCheckbox);
		
		firstName.sendKeys(_firstname);
		lastName.sendKeys(_lastname);
		company.sendKeys(_company);
		addressLine1.sendKeys(address_line1);
		addressLine2.sendKeys(address_line2);
		
		new Select(countryName).selectByVisibleText(country);
		stateName.sendKeys(state);
		cityName.sendKeys(city);
		zipcode.sendKeys(_zipcode);
		mobileNumber.sendKeys(mobile_num);
		
		ClickUtil.safeClick(driver, createAccountBtn);
		return new AccountCreatedPage();
		
	}
	
	
}
