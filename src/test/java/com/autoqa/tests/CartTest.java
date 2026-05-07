package com.autoqa.tests;

import com.autoqa.base.BaseTest;
import com.autoqa.pages.CartPage;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test
    public void verifyCart() {

        CartPage cartPage =
                new CartPage(driver);

        cartPage.addProductToCart();
    }
}