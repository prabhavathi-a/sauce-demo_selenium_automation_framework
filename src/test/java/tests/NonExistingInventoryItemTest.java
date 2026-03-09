package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class NonExistingInventoryItemTest extends BaseTest {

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
        String productName = "Sauce Labs Mouse";

        inventoryPage.addProductToCart(productName);

        // Step 3: Validate cart badge
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), 1,
                "Cart badge count mismatch after adding one item.");

        // Step 4: Navigate to cart
        inventoryPage.openCart();

        // Hard gate – ensure cart page loaded
        Assert.assertTrue(cartPage.isLoaded(),
                "Cart page did not load.");

        // Step 5: Validate item in cart
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(cartPage.isProductPresent(productName),
                "Expected product not found in cart.");

        softAssert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart item count mismatch.");

        softAssert.assertAll();
    }
}
