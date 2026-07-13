package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void verifySuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Execute login action
        loginPage.loginToApplication("standard_user", "secret_sauce");
        
        // Verify user is redirected to inventory dashboard
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("inventory.html"), "Redirection failed: User not logged in!");
        System.out.println("✅ UI Test Passed: Successful authentication and dashboard load.");
    }

    @Test(priority = 2)
    public void verifyInvalidCredentialsErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        
        // Execute invalid login attempt
        loginPage.loginToApplication("invalid_user", "wrong_password");
        
        // Verify inline error messaging
        String errorMsg = loginPage.getErrorMessageText();
        Assert.assertTrue(errorMsg.contains("Username and password do not match"), "Error message assertion failed!");
        System.out.println("✅ UI Test Passed: Invalid credentials correctly trapped with error banner.");
    }
}