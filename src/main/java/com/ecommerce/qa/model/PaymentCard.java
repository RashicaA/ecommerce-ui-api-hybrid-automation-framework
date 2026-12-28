package com.ecommerce.qa.model;

public class PaymentCard {

	
	private String nameOnCard;
	private String cardNumber;
	private String cvc;
	private String expiryMonth;
	private String expiryYear;
	
	public PaymentCard() {}
	
	public String getNameOnCard() {
		return nameOnCard;
	}
	
	public String getCardNumber() {
		return cardNumber;
	}
	
	public String getCvc() {
		return cvc;
	}
	
	public String getExpiryMonth() {
		return expiryMonth;
	}
	
	public String getExpiryYear() {
		return expiryYear;
	}
	
	
}
