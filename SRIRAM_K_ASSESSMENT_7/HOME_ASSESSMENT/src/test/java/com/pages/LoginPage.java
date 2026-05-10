package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    By signupLoginBtn = By.xpath("//a[contains(text(),'Signup / Login')]");
    By loginUsername = By.xpath("//input[@data-qa='login-email']");
    By loginPassword = By.xpath("//input[@data-qa='login-password']");
    By loginBtn = By.xpath("//button[@data-qa='login-button']");
    By logOutBtn = By.xpath("//a[contains(text(),'Logout')]");

    By loginErrorMsg = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    By regName = By.xpath("//input[@data-qa='signup-name']");
    By regEmail = By.xpath("//input[@data-qa='signup-email']");
    By regBtn = By.xpath("//button[@data-qa='signup-button']");
    By worngRegMsg = By.xpath("//p[contains(text(),'Email Address already exist!')]");

    public void login(String email, String password) {

        log.info("Login with: " + email);

        safeClick(signupLoginBtn);

        type(loginUsername, email);
        type(loginPassword, password);

        safeClick(loginBtn);

        String actual = wait.until(ExpectedConditions.visibilityOfElementLocated(logOutBtn)).getText();
        Assert.assertEquals(actual, "Logout");
    }

    public void invalidLogin(String email, String password) {

        log.info("Invalid login test");

        safeClick(signupLoginBtn);

        type(loginUsername, email);
        type(loginPassword, password);

        safeClick(loginBtn);

        String actual = wait.until(ExpectedConditions.visibilityOfElementLocated(loginErrorMsg)).getText();
        Assert.assertEquals(actual, "Your email or password is incorrect!");
    }

    public void alreadyExistingUser(String name, String email) {
    	
    	

        log.info("Existing user test");

        safeClick(signupLoginBtn);
        
        type(regName, name);
        type(regEmail, email);

        safeClick(regBtn);

        String actual = wait.until(ExpectedConditions.visibilityOfElementLocated(worngRegMsg)).getText();
        Assert.assertEquals(actual, "Email Address already exist!");
    }
}