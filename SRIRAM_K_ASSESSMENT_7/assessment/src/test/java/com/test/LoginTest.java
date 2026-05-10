package com.test;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.Listener.itestListner;
import com.pages.Login;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Listeners(itestListner.class)
public class LoginTest extends BaseTest {

    private static final Logger log = LogManager.getLogger(LoginTest.class);

    
    @Test(priority = 1)
    public void registerTest() {

        log.info("Starting Register Test");

        Login login = new Login(getDriver());

        String email = "user" + System.currentTimeMillis() + "@gmail.com";

        login.clickSignUp("Sriram", email);

        login.registerForm(
                "Test@123",
                "Sriram",
                "Titoo",
                "ABC Pvt Ltd",
                "Chennai",
                "Tamil Nadu",
                "TN",
                "Chennai",
                "600001",
                "9876543210"
        );

        log.info("Register Test Completed");
    }

    
    @Test(priority = 2 ,  dataProvider = "iexistsData", dataProviderClass = com.utilities.excelData.class)
    public void registerExistingUser(String name , String email ) {

        log.info("Starting Existing User Registration Test");

        Login login = new Login(getDriver());

        login.clickSignUp(name , email);  

        login.verifyExistingUserError();

        log.info("Existing User Test Completed");
    }

    
    @Test(priority = 3, dataProvider = "validData", dataProviderClass = com.utilities.excelData.class)
    public void loginTest(String email, String password) {

        log.info("Starting Valid Login Test");

        Login login = new Login(getDriver());

        login.valLogin(email, password);
        login.verifyUserLoggedIn();   

        log.info("Valid Login Test Completed");
    }

    
    @Test(priority = 4, dataProvider = "invalidData", dataProviderClass = com.utilities.excelData.class)
    public void incorrectLoginTest(String email, String password) {

        log.info("Starting Invalid Login Test");

        Login login = new Login(getDriver());

        login.invalidLogin(email, password);

        log.info("Invalid Login Test Completed");
    }
}