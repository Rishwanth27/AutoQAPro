package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.clickSignupLogin();

        loginPage.login(
                "wrong@gmail.com",
                "wrong123"
        );

        // Intentional Failure
        Assert.fail();
    }
}