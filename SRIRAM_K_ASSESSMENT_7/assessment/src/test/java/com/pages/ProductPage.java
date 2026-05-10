package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProductPage {

    WebDriver driver;
    WebDriverWait wait;
    private static final Logger log = LogManager.getLogger(ProductPage.class);

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[contains(text(),'Products')]")
    WebElement productsBtn;

    @FindBy(id = "search_product")
    WebElement searchBox;

    @FindBy(id = "submit_search")
    WebElement searchBtn;

    @FindBy(xpath = "//div[@class='productinfo text-center']/p")
    WebElement productName;

    @FindBy(xpath = "(//a[contains(text(),'Add to wishlist')])[1]")
    WebElement addWishlist;

    public void searchProduct(String keyword) {

        log.info("Searching product: {}", keyword);

        productsBtn.click();
        searchBox.sendKeys(keyword);
        searchBtn.click();

        String name = wait.until(ExpectedConditions.visibilityOf(productName)).getText();

        Assert.assertTrue(name.toLowerCase().contains(keyword.toLowerCase()),
                "Product name does not match search");

        log.info("Product search verified");
    }

    public void addToWishlist() {

        log.info("Adding product to wishlist");
        wait.until(ExpectedConditions.elementToBeClickable(addWishlist)).click();
    }
    
    
}