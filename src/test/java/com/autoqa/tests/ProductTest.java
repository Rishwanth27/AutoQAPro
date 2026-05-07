package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.ProductPage;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    @Test
    public void verifyProductSearch() {

        ProductPage productPage =
                new ProductPage(driver);

        productPage.searchProduct("Tshirt");
    }
}