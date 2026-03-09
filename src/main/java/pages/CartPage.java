package pages;

import base.BasePage;
import driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class CartPage extends BasePage {

    private Logger logger= LogManager.getLogger(CartPage.class);

    public CartPage(WebDriver driver) {
        super(driver);
    }

    // =========================
    // Locators
    // =========================

    private final By cartTitle = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By checkoutButton = By.id("checkout");

    // =========================
    // Page State Validation
    // =========================

    public boolean isLoaded() {
        boolean isLoaded=false;
        logger.info("Verifying if CartPage is loaded");
        isLoaded=getCurrentURL().contains("cart") && getText(cartTitle).equalsIgnoreCase("Your Cart");
        logger.info("Successfully verified the CartPage loading");
        return isLoaded;
    }

    // =========================
    // Business Actions
    // =========================

    public void clickCheckout() {
        logger.info("Checking out the cart");
        click(checkoutButton);
        logger.info("Successfully clicked on Checkout button on CartPage");
    }

    // =========================
    // Validations
    // =========================

    public int getCartItemCount() {
        int cartItemCount=0;
        logger.info("Getting the product count in the cart");

        cartItemCount= driver.findElements(cartItems).size();
        logger.info("Successully got the product count in the cart");
        return cartItemCount;
    }

    public boolean isProductPresent(String productName) {
        boolean isProductPresent=false;
logger.info("Verifying if added product {} is present in the cart",productName);
        List<WebElement> items = getElements(cartItems);

        for (WebElement item : items) {
            String name = getText(item.findElement(By.className("inventory_item_name")));
            if (name.equals(productName)) {
                isProductPresent= true;
            }
        }
logger.info("Successfully verified the added product {} in the cart",productName);
        return isProductPresent;
    }

    public void removeProduct(String productName) {
        logger.info("Removing product {} from cart",productName);
        driver.findElement(
                By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='cart_item']//button[text()='Remove']")
        ).click();
        logger.info("Removed product {} from cart",productName);
    }
}