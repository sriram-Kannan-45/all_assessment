package com.tests;

import org.testng.annotations.Test;


import com.pages.LoginPage;
public class LoginTest extends BaseTest	

{
  
	@Test(dataProvider = "validData" , dataProviderClass = com.utilities.ExcelUtility.class)
	
	public void loginTest(String email, String password) {
		LoginPage loginPage = new LoginPage(getDriver());

		loginPage.login(email, password);

	}
  
	@Test(dataProvider = "invalidData" , dataProviderClass = com.utilities.ExcelUtility.class)
	public void invalidLoginTest(String email, String password) {
		LoginPage loginPage = new LoginPage(getDriver());

		loginPage.invalidLogin(email, password);

	}
	
	@Test(dataProvider = "existsData" , dataProviderClass = com.utilities.ExcelUtility.class)
	public void existingUserLoginTest(String name, String email) {
		LoginPage loginPage = new LoginPage(getDriver());

		loginPage.alreadyExistingUser(name, email);

	}
	
}
