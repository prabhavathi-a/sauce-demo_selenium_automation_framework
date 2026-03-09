package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginWithWrongPasswordTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    @BeforeMethod
    public void initPages(){
        loginPage=new LoginPage(driver);
        inventoryPage=new InventoryPage(driver);
    }

    @Test
    public void invalidLoginTest() {
        logger.info("Starting invalid login test");
        loginPage.login("standard_user", "wrong");

        // Page-level validation
        Assert.assertEquals(loginPage.getErrorMessage(),"Epic sadface: Username and password do not match any user in this service");

        logger.info("Invalid Login test completed successfully");


    }
}
