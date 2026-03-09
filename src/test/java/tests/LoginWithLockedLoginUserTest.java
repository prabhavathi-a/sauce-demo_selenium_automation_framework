package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginWithLockedLoginUserTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    @BeforeMethod
    public void initPages(){
        loginPage=new LoginPage(driver);
        inventoryPage=new InventoryPage(driver);
    }

    @Test
    public void lockedUserLoginTest() {
        logger.info("Starting locked login test");
        loginPage.login("locked_out_user", "secret_sauce");



        // Hard stop test validation

        Assert.assertEquals(loginPage.getErrorMessage(),"Epic sadface: Sorry, this user has been locked out.");
        logger.info("Locked Login test completed successfully");

    }
}
