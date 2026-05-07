package com.autoqa.pages;

import com.autoqa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    public ProductPage(WebDriver driver) {

        super(driver);
    }

    By products =
            By.xpath("//a[contains(text(),'Products')]");

    By searchBox =
            By.id("search_product");

    By searchButton =
            By.id("submit_search");

    public void searchProduct(String product) {

        driver.findElement(products).click();

        driver.findElement(searchBox).sendKeys(product);

        driver.findElement(searchButton).click();
    }
}