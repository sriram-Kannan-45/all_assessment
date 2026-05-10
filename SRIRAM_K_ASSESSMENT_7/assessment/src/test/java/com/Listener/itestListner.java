package com.Listener;

import org.testng.*;
import org.openqa.selenium.*;
import com.test.BaseTest;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.text.SimpleDateFormat;
import java.util.Date;

public class itestListner implements ITestListener {

    public void onTestFailure(ITestResult result) {

        try {
            WebDriver driver = ((BaseTest) result.getInstance()).getDriver();

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            FileUtils.copyFile(src,
                    new File("screenshots/" + result.getName() + "_" + time + ".png"));

        } catch (Exception e) {
        }
    }
}