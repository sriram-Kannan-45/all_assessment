package com.utilities;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class deomScreenShot 

{
	
	public String takeScreenShot() 
	
	{
		
		try
		{
			WebDriver driver = com.tests.BaseTest.getDriver();
			
			String screenshotPath = "screenshots/screenshot_" + System.currentTimeMillis() + ".png" ;
			
			File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			
			FileUtils.copyFile(srcFile, new File(screenshotPath));
			
			return screenshotPath;
		}
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}

}
