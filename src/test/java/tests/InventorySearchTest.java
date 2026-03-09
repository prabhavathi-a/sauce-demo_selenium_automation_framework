package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class InventorySearchTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void initPages(){
        loginPage=new LoginPage(driver);
        inventoryPage=new InventoryPage(driver);
    }
    @Test
    public void searchInventoryForTheItem() {
        logger.info("Starting valid login test");
        loginPage.login("standard_user", "secret_sauce");
        Assert.assertTrue(inventoryPage.isItemFound("Sauce Labs Fleece Jack"));
    }



}
