package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Login extends Base {

    private static final Logger log = LogManager.getLogger(Login.class);

    public Login(WebDriver driver) {
        super(driver);
    }

    
    private By signUp = By.xpath("//a[contains(text(),'Signup / Login')]");
    private By regName = By.xpath("//input[@placeholder='Name']");
    private By regEmail = By.xpath("//form[@action='/signup']//input[@placeholder='Email Address']");
    private By signUpBtn = By.xpath("//button[@data-qa='signup-button']");

    private By mr = By.id("id_gender1");
    private By passwordField = By.id("password");

    private By day = By.id("days");
    private By month = By.id("months");
    private By year = By.id("years");

    private By newsLetter = By.id("newsletter");
    private By offers = By.id("optin");

    private By firstNameField = By.id("first_name");
    private By lastNameField = By.id("last_name");
    private By companyField = By.id("company");
    private By addressField = By.id("address1");
    private By address2Field = By.id("address2");

    private By country = By.id("country");

    private By stateField = By.id("state");
    private By cityField = By.id("city");
    private By zipCodeField = By.id("zipcode");
    private By mobileField = By.id("mobile_number");

    private By createAccBtn = By.xpath("//button[text()='Create Account']");

    private By logEmail = By.xpath("//input[@data-qa='login-email']");
    private By logPassword = By.xpath("//input[@data-qa='login-password']");
    private By logInBtn = By.xpath("//button[text()='Login']");

    private By logout = By.xpath("//a[contains(text(),'Logout')]");
    private By loginError = By.xpath("//p[text()='Your email or password is incorrect!']");
    private By accountCreated = By.xpath("//h2[@data-qa='account-created']");
    

    private By emailExistsError = By.xpath("//p[text()='Email Address already exist!']");


    private By loggedUser = By.xpath("//a[contains(text(),'Logged in as')]");


   
    public void verifyExistingUserError() {

        log.info("Verifying existing email error message");

        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(emailExistsError)).isDisplayed(),
            "Existing email error not displayed"
        );

        log.info("Existing email error verified");
    }


   
    public void verifyUserLoggedIn() {

        log.info("Verifying logged-in user in navbar");

        Assert.assertTrue(
            wait.until(ExpectedConditions.visibilityOfElementLocated(loggedUser)).isDisplayed(),
            "User name not visible after login"
        );

        log.info("User successfully logged in");
    }

   
    public void clickSignUp(String name, String email) {

        log.info("Opening Signup/Login page");
        wait.until(ExpectedConditions.elementToBeClickable(signUp)).click();

        log.info("Entering signup name: {}", name);
        wait.until(ExpectedConditions.visibilityOfElementLocated(regName)).sendKeys(name);

        log.info("Entering signup email: {}", email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(regEmail)).sendKeys(email);

        log.info("Handling Ads / iframe if present");

        
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("aswift_2")));
        } catch (Exception e) {
            log.warn("Ad iframe not present or already gone");
        }

        log.info("Clicking Signup button safely");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(signUpBtn));

      
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);

        // Normal click
        try {
            btn.click();
        } catch (Exception e) {
            log.warn("Normal click failed, using JS click");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }

   
    public void registerForm(String password, String firstName, String lastName,
                             String company, String address, String address2,
                             String state, String city, String zipCode, String mobileNumber) {

        log.info("Filling registration form");

        wait.until(ExpectedConditions.visibilityOfElementLocated(mr)).click();

        log.info("Entering password");
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);

        log.info("Selecting DOB");
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(day))).selectByIndex(1);
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(month))).selectByIndex(1);
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(year))).selectByIndex(1);

        wait.until(ExpectedConditions.visibilityOfElementLocated(newsLetter)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(offers)).click();

        log.info("Entering address details");
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameField)).sendKeys(firstName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameField)).sendKeys(lastName);
        wait.until(ExpectedConditions.visibilityOfElementLocated(companyField)).sendKeys(company);
        wait.until(ExpectedConditions.visibilityOfElementLocated(addressField)).sendKeys(address);
        wait.until(ExpectedConditions.visibilityOfElementLocated(address2Field)).sendKeys(address2);

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(country))).selectByVisibleText("India");

        wait.until(ExpectedConditions.visibilityOfElementLocated(stateField)).sendKeys(state);
        wait.until(ExpectedConditions.visibilityOfElementLocated(cityField)).sendKeys(city);
        wait.until(ExpectedConditions.visibilityOfElementLocated(zipCodeField)).sendKeys(zipCode);
        wait.until(ExpectedConditions.visibilityOfElementLocated(mobileField)).sendKeys(mobileNumber);

        log.info("Submitting account creation");
        wait.until(ExpectedConditions.visibilityOfElementLocated(createAccBtn)).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(accountCreated)).isDisplayed(),
                "Account creation failed"
        );

        log.info("Account created successfully");
    }

   
    public void valLogin(String email, String password) {

        log.info("Starting valid login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(signUp)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logEmail)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(logPassword)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(logInBtn)).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(logout)).isDisplayed(),
                "Login failed"
        );

        log.info("Login successful");
    }

   
    public void invalidLogin(String email, String password) {

        log.info("Starting invalid login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(signUp)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(logEmail)).sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(logPassword)).sendKeys(password);
        wait.until(ExpectedConditions.visibilityOfElementLocated(logInBtn)).click();

        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(loginError)).isDisplayed(),
                "Error message not shown"
        );

        log.info("Invalid login verified");
    }
}