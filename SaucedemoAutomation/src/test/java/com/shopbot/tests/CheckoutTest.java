package com.shopbot.tests;

import com.shopbot.base.BaseTest;
import com.shopbot.pages.CartPage;
import com.shopbot.pages.CheckoutPage;
import com.shopbot.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void verifyCompleteCheckoutFlow() {

        System.out.println("Executing Checkout Test - Samanvitha");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");

        driver.findElement(By.cssSelector("[data-test='add-to-cart-sauce-labs-backpack']")).click();

        CartPage cartPage = new CartPage(driver);
        cartPage.clickCartIcon();
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Step 1: Fill
        checkoutPage.fillCustomerInformation("Samanvitha", "Kumar", "500001");

        // Step 2: Verify name BEFORE continue
        String name = checkoutPage.getEnteredFirstName();
        Assert.assertEquals(name, "Samanvitha");

        // Step 3: Continue → go to overview
        checkoutPage.clickContinue();

        // Step 4: Now read safely (after wait)
        String itemName = checkoutPage.getItemNameInOverview();
        String totalPrice = checkoutPage.getTotalPrice();

        Assert.assertTrue(itemName.contains("Sauce Labs Backpack"));
        Assert.assertTrue(totalPrice.contains("32.39"));

        checkoutPage.clickFinish();

        Assert.assertTrue(checkoutPage.isOrderSuccessful());

        System.out.println("Checkout PASSED - Samanvitha");
    }
}