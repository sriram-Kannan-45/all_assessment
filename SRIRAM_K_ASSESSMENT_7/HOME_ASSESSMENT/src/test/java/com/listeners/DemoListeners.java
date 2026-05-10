package com.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;

public class DemoListeners implements ITestListener 

{

	public static Logger log = LogManager.getLogger(DemoListeners.class);
	
	@Override
	public void onTestStart(org.testng.ITestResult result) 
	{
		log.info("Test Started: " + result.getName());
	}
	
	@Override
	public void onTestSuccess(org.testng.ITestResult result) 
	{
		log.info("Test Passed: " + result.getName());
	}
	
	@Override
	public void onTestFailure(org.testng.ITestResult result) 
	{
		String screenshotPath = new com.utilities.deomScreenShot().takeScreenShot();
		
		log.error("Test Failed: " + result.getName() + ". Screenshot saved at: " + screenshotPath);
	}
	
}
