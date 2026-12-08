package com.ecommerce.qa.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.util.WaitUtil;

public class AccountInfoPage extends TestBase {

//	Page Factory - OR

	@FindBy(xpath = "//h2[contains(.,'Enter Account Information')]")
	WebElement enterAccountInfoHeading;

	@FindBy(id= "id_gender1")
	WebElement firstRadiobtn;

	@FindBy(css= "input[data-qa='name']")
	WebElement userName;

	@FindBy(css= "input[data-qa='email']")
	WebElement email;

	@FindBy(id= "password")
	WebElement pwd;

	@FindBy(id= "days")
	WebElement day;

	@FindBy(id= "months")
	WebElement month;

	@FindBy(id= "years")
	WebElement year;

	@FindBy(linkText= "Sign up for our newsletter!")
	WebElement newsletterBtn;

	@FindBy(partialLinkText= "Receive")
	WebElement receiveOffersbtn;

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
	WebElement country;

	@FindBy(id= "state")
	WebElement state;
	
	@FindBy(id= "city")
	WebElement city;
	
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
	
	
}
