package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutSuccessTest extends BaseTest{
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutInfoPage checkoutInfoPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;


    @BeforeMethod
    public void initPages(){
        loginPage=new LoginPage(driver);
        inventoryPage=new InventoryPage(driver);
        cartPage=new CartPage(driver);
        checkoutInfoPage=new CheckoutInfoPage(driver);
        checkoutOverviewPage=new CheckoutOverviewPage(driver);
        checkoutCompletePage=new CheckoutCompletePage(driver);

    }

    @Test(description = "Verify user can complete checkout successfully")
    public void verifyAddSingleItemToCart() {
        logger.info("Starting add to cart test");
        // Step 1: Login
        loginPage.login("standard_user", "secret_sauce");
        // Hard gate – ensure inventory page loaded
        Assert.assertTrue(inventoryPage.isInventoryDisplayed(),
                "Inventory page did not load after login.");

        // Step 2: Add item
        String productName = "Sauce Labs Backpack";

        inventoryPage.addProductToCart(productName);

        // Step 3: Validate cart badge
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1,
                "Cart badge count mismatch after adding one item.");

        // Step 4: Navigate to cart
        inventoryPage.openCart();

        // Step 5: Hard gate – ensure cart page loaded
        Assert.assertTrue(cartPage.isLoaded(),
                "Cart page did not load.");

        // Step 6: Navigate to checkout
        cartPage.clickCheckout();

        //Step 7: Hard gate - ensure checkout page is loaded
        Assert.assertTrue(checkoutInfoPage.isLoaded(), "CheckoutInfo page did not load");

        //Step 8: Enter checkout info and continue

        checkoutInfoPage.fillCheckoutInfo("Prabha", "A", "560016");
        checkoutInfoPage.continueCheckout();

        //Step 7: Hard gate - ensure checkout page is loaded
        Assert.assertTrue(checkoutOverviewPage.isLoaded(), "CheckoutOverview page did not load");


        //Step 9: finish checkout
        checkoutOverviewPage.finishCheckout();
        //Step 7: Hard gate - ensure checkoutComplete page is loaded
        Assert.assertTrue(checkoutCompletePage.isLoaded(), "CheckoutComplete page did not load");

        //Step 8: Verify success message

        Assert.assertEquals(checkoutCompletePage.getCheckoutCompletionStatusMessage(), "Thank you for your order!");


    }
}
