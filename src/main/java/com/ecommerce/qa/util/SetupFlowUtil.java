package com.ecommerce.qa.util;

import com.ecommerce.qa.base.TestBase;
import com.ecommerce.qa.pages.AccountCreatedPage;
import com.ecommerce.qa.pages.AccountInfoPage;
import com.ecommerce.qa.pages.HomePage;
import com.ecommerce.qa.pages.SignUpPage;

public class SetupFlowUtil extends TestBase{
	
	public AccountInfoPage goToAccountInfoPage(String email) {
		HomePage homePage = new HomePage();
		homePage.clickSignup_LoginLink();
		SignUpPage signupPage = new SignUpPage();
		return signupPage.signup(prop.getProperty("signup.username"), email);
	}

	public AccountCreatedPage createAccount() {
		AccountInfoPage accountinfoPage = goToAccountInfoPage(DataUtil.generateEmail());
		return accountinfoPage.fillAccountDetails(prop.getProperty("signup.password"),
				prop.getProperty("signup.dob.day"), prop.getProperty("signup.dob.month"),
				prop.getProperty("signup.dob.year"), prop.getProperty("signup.firstname"),
				prop.getProperty("signup.lastname"), prop.getProperty("signup.company"),
				prop.getProperty("signup.address1"), prop.getProperty("signup.address2"),
				prop.getProperty("signup.country"), prop.getProperty("signup.state"), prop.getProperty("signup.city"),
				prop.getProperty("signup.zipcode"), prop.getProperty("signup.mobile_number"));
	}
}
