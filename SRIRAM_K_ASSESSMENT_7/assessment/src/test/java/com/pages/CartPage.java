package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(CartPage.class);

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Cart')]")
    WebElement cart;

    @FindBy(xpath = "//tr")
    WebElement cartItem;

    @FindBy(xpath = "//a[contains(text(),'Proceed To Checkout')]")
    WebElement checkoutBtn;

    public void verifyCart() {

        log.info("Verifying cart");

        cart.click();

        Assert.assertTrue(cartItem.isDisplayed(), "Cart item missing");

        log.info("Cart verified");
    }

    public void proceedCheckout() {
        checkoutBtn.click();
    }
}