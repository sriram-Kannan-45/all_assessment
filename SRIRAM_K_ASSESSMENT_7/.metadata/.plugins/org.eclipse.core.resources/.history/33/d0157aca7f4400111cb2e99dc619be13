package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WishlistPage {

    WebDriver driver;
    WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(WishlistPage.class);

    public WishlistPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'View Wishlist')]")
    WebElement viewWishlist;

    @FindBy(xpath = "//table//td[2]")
    WebElement productName;

    @FindBy(xpath = "//table//td[3]")
    WebElement productPrice;

    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    WebElement addToCart;

    public void verifyWishlist() {

        log.info("Verifying wishlist");

        viewWishlist.click();

        Assert.assertTrue(productName.isDisplayed(), "Product name missing");
        Assert.assertTrue(productPrice.isDisplayed(), "Product price missing");

        log.info("Wishlist verified");
    }

    public void moveToCart() {

        log.info("Moving product to cart");
        addToCart.click();
    }
}