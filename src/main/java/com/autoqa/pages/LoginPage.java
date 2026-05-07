package com.autoqa.pages;

import com.autoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {

        super(driver);
    }

    By signupLogin =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    By email =
            By.xpath("//input[@data-qa='login-email']");

    By password =
            By.xpath("//input[@data-qa='login-password']");

    By loginButton =
            By.xpath("//button[@data-qa='login-button']");

    public void clickSignupLogin() {

        driver.findElement(signupLogin).click();
    }

    public void login(String userEmail,
                      String userPassword) {

        driver.findElement(email).sendKeys(userEmail);

        driver.findElement(password).sendKeys(userPassword);

        driver.findElement(loginButton).click();
    }
}