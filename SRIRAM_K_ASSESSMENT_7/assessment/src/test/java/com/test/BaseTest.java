package com.test;

import org.testng.annotations.Test;

import com.pages.Base;

import org.openqa.selenium.WebDriver;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class BaseTest

{
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	@BeforeMethod
	public void beforeMethod() {
		
		driver.set(new ChromeDriver());
		
		getDriver().manage().window().maximize();
		
		getDriver().get("https://www.automationexercise.com/");
		
		Base base = new Base(getDriver());

	}

	public WebDriver getDriver() 
	
	{
		return driver.get();
	}

	@AfterMethod
	public void afterMethod()

	{
		driver.get().quit();
	}

}
