package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartValidationFailureTest extends BaseTest {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;

    @BeforeMethod
    public void initPages(){
        loginPage=new LoginPage(driver);
        inventoryPage=new InventoryPage(driver);
        cartPage=new CartPage(driver);
    }

    @Test(description = "Verify user can add a single item to cart")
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
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 2,
                "Cart badge count mismatch after adding one item.");


    }
}
