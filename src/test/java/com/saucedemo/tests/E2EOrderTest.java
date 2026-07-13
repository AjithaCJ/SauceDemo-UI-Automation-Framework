package com.saucedemo.tests;

import com.saucedemo.pages.CartAndCheckoutPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class E2EOrderTest extends BaseTest {

    @Test(priority = 1)
    public void verifyCompleteProductPurchaseFlow() {
        // 1. Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.loginToApplication("standard_user", "secret_sauce");

        // 2. Add product to cart & verify badge update
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");
        
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartItemCount(), "1", "Cart badge count mismatch!");
        System.out.println("🛒 Product successfully added to cart. Badge updated.");

        // 3. Navigate to Cart & Checkout
        inventoryPage.goToCart();
        CartAndCheckoutPage checkoutPage = new CartAndCheckoutPage(driver);
        checkoutPage.clickCheckout();

        // 4. Enter User Info & Place Order
        checkoutPage.enterShippingInformation("Ajith", "CJ", "641001");
        checkoutPage.finishOrder();

        // 5. Assert Order Confirmation Banner
        String confirmationText = checkoutPage.getOrderConfirmationMessage();
        Assert.assertEquals(confirmationText, "Thank you for your order!", "E2E Order completion failed!");
        System.out.println("🎉 E2E Flow Passed: Full purchase flow automated successfully!");
    }
}