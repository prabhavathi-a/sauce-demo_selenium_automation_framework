package tests;

import base.BaseTest;
import driver.DriverFactory;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;


    @BeforeMethod
    public void initPages(){
         loginPage=new LoginPage(driver);
         inventoryPage=new InventoryPage(driver);
    }

    @Test
    public void validLoginTest() {
        logger.info("Starting valid login test");
        loginPage.login("standard_user", "secret_sauce");

        // Hard gate
        Assert.assertTrue(inventoryPage.isInventoryDisplayed(),
                "Inventory page did not load after login");
        logger.info("Login test completed successfully");

        // Page-level validation
        SoftAssert softAssert = new SoftAssert();

        softAssert.assertTrue(inventoryPage.isProductListVisible(),
                "Product list not visible");

        softAssert.assertEquals(inventoryPage.getProductCount(), 6,
                "Unexpected product count");

        softAssert.assertTrue(inventoryPage.isCartIconDisplayed(),
                "Cart icon missing");

        softAssert.assertAll();
    }
}