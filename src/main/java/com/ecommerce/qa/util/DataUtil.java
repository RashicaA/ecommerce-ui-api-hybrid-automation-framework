package com.ecommerce.qa.util;

public class DataUtil {
	
	public static String generateEmail() {
		return "testuser.qa" + System.currentTimeMillis() + "@test.com";
	}
	
//	public static String generateUsername() {
//		return "User" + System.currentTimeMillis();
//	}

}
