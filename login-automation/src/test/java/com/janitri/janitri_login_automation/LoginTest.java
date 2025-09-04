package com.janitri.janitri_login_automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginButtonDisabledWhenFieldAreEmpty() {
        LoginPage loginPage = new LoginPage(driver);
        Assert.assertFalse(loginPage.isLoginButtonEnabled(),
                "Login button should be disabled when fields are empty");
    }

    @Test
    public void testPasswordMaskedbutton() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword("Secret@123");
        Assert.assertEquals(loginPage.getPasswordInputType(), "password",
                "Password should be masked");

        loginPage.togglePasswordVisibility();
        Assert.assertEquals(loginPage.getPasswordInputType(), "text",
                "Password should be visible after toggle");
    }

    @Test
    public void testInvalidLoginShowErrorMsg() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserId("invalid@janitri.in");
        loginPage.enterPassword("wrongpass");
        loginPage.clickLogin();

        String error = loginPage.getErrorMessage();
        System.out.println("Error Message: " + error);
        Assert.assertTrue(error.contains("Invalid") || error.contains("incorrect"),
                "Error message should indicate invalid login");
    }

    @Test
    public void testPageElementsPresence() {
        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue(loginPage.isElementPresent(By.id("email")), "User ID field should be present");
        Assert.assertTrue(loginPage.isElementPresent(By.id("password")), "Password field should be present");
        Assert.assertTrue(loginPage.isElementPresent(By.xpath("//button[contains(text(),'Login')]")),
                "Login button should be present");
    }
}
