package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.InventoryPage;
import pages.LoginPage;

public class SortByPriceLowToHighTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;


    @BeforeMethod
    public void initPages(){
        loginPage=new LoginPage(driver);
        inventoryPage=new InventoryPage(driver);
    }
    @Test(description = "verify if the sort order is applied in correct manner")
    public void VerifySortOrder() {
        logger.info("Starting valid login test");
        loginPage.login("standard_user", "secret_sauce");

        // Hard gate
        Assert.assertTrue(inventoryPage.isInventoryDisplayed(),
                "Inventory page did not load after login");
        logger.info("Login test completed successfully");

        // select sort dropdown
        inventoryPage.selectSortMethod("Price (low to high)");

        //verify if the sorting has been applied
        Assert.assertTrue(inventoryPage.verifyInventoryIsSortedLowToHigh(), "Inventory isn't sorted in ascending order");
    }

}
