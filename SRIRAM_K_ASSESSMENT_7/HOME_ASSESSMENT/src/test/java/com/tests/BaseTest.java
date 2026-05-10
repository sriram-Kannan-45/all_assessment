package com.tests;

import org.testng.annotations.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.List;

@Listeners(com.listeners.DemoListeners.class)
public class BaseTest {

    public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeMethod
    public void beforeMethod() {

        ChromeOptions option = new ChromeOptions();

        // Basic blocking
        option.addArguments("--disable-notifications");
        option.addArguments("--disable-infobars");
        option.addArguments("--disable-extensions");

        driver.set(new ChromeDriver(option));

        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        getDriver().get("https://automationexercise.com/");

        // 🔥 Handle ads/popup globally
        handleAdsPopup();
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    @AfterMethod
    public void afterMethod() {
        if (getDriver() != null) {
            getDriver().quit();
            driver.remove();
        }
    }

    // 🔥 UNIVERSAL POPUP HANDLER
    public void handleAdsPopup() {
        try {
            WebDriver driver = getDriver();

            // Small wait for popup
            Thread.sleep(2000);

            // 1️⃣ Handle iframe ads
            List<WebElement> iframes = driver.findElements(By.tagName("iframe"));

            for (WebElement frame : iframes) {
                try {
                    driver.switchTo().frame(frame);

                    List<WebElement> closeBtns = driver.findElements(
                            By.xpath("//button | //span | //div[contains(text(),'Close')]")
                    );

                    if (!closeBtns.isEmpty()) {
                        closeBtns.get(0).click();
                        driver.switchTo().defaultContent();
                        return;
                    }

                    driver.switchTo().defaultContent();

                } catch (Exception ignored) {
                    driver.switchTo().defaultContent();
                }
            }

            // 2️⃣ Direct popup (no iframe)
            List<WebElement> close = driver.findElements(
                    By.xpath("//*[text()='Close' or contains(@class,'close')]")
            );

            if (!close.isEmpty()) {
                close.get(0).click();
            }

        } catch (Exception e) {
            System.out.println("No popup appeared");
        }
    }
}