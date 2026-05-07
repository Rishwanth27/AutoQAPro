package com.autoqa.pages;

import com.autoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

    public CartPage(WebDriver driver) {

        super(driver);
    }

    By addToCart =
            By.xpath("(//a[contains(text(),'Add to cart')])[1]");

    public void addProductToCart() {

        driver.findElement(addToCart).click();
    }
}