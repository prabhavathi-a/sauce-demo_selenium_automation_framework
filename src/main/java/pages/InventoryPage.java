package pages;

import base.BasePage;
import driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.CheckOrderOfListItemsUtil;

import javax.swing.*;
import java.time.Duration;
import java.util.List;


public class InventoryPage extends BasePage {


    private static final Logger logger =
            LogManager.getLogger(InventoryPage.class);

    // Enum to represent sorting order
    public enum Order {
        ASCENDING, DESCENDING, NOT_SORTED
    }

    private final By inventoryContainer = By.id("inventory_container");
    private final By itemName=By.className("inventory_item_name");
    private final By cart=By.className("shopping_cart_link");
    private final By productList=By.className("inventory_list");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By productSortContainer=By.className("product_sort_container");
    private final By inventoryItemPrice=By.className("inventory_item_price");
    private By addToCartButtonByProduct(String productName) {
        return By.xpath(String.format(
                "//div[@class='inventory_item'][.//div[text()='%s']]//button[text()='Add to cart']",
                productName
        ));
    }



    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isInventoryDisplayed() {
        boolean isInventoryDisplayed=false;
        logger.info("verifying if inventory page is displayed");
        isInventoryDisplayed= isDisplayed(inventoryContainer);
        logger.info("Successfully verified inventory page display");
        return isInventoryDisplayed;
    }

    public boolean isItemFound(String item){
        List<WebElement> list=getElements(itemName);
        boolean found= list.stream().map(WebElement::getText).anyMatch(name->name.equalsIgnoreCase(item));
         if(found){
             logger.info("Item found");
         }else{
             logger.info("Item not found");
         }
         return found;
    }
    public int getProductCount(){
        return getElements(itemName).size();
    }
    public boolean isCartIconDisplayed(){
        boolean isCartDisplayed=false;
     logger.info("Verifying if cart icon is displayed");
        isCartDisplayed= isDisplayed(cart);
        return isCartDisplayed;
    }
    public boolean isProductListVisible(){
        logger.info("Verifying if the product list is visible");
        boolean isProductListAvailable=false;
         waitForVisible(productList);
        isProductListAvailable= isDisplayed(productList);
        logger.info("Successfully verified if product list is displayed");
        return isProductListAvailable;
    }

    public void addProductToCart(String productName){
        logger.info("Adding product {} to cart", productName);
        click(addToCartButtonByProduct(productName));
        logger.info("Successfully added product {} to cert",productName);
    }



    public int getCartBadgeCount() {
logger.info("Getting cart badge count");
int cartCount=0;
        List<WebElement> badges = getElements(cartBadge);
        if (badges.isEmpty()) {
            return cartCount;
        }

        String badgeText = badges.get(0).getText().trim();
        cartCount=Integer.parseInt(badgeText);
        return cartCount;
    }

    public void openCart(){
logger.info("Opening the cart");
       click(cart);
        logger.info("Successfully opened the cart");
    }
    public void selectSortMethod(String sortOption){
        logger.info("Selecting sort method");

        selectByVisibleText(productSortContainer,sortOption);
logger.info("Successfully selected sort method");
    }
    public boolean verifyInventoryIsSortedLowToHigh(){
        logger.info("Verifying if the inventory is sorted in ascending order or not");
        boolean isInventorySortedInAscendingOrder=true;
        List<WebElement> inventoryItemPrices=getElements(inventoryItemPrice);
        if (inventoryItemPrices.isEmpty()){
            return isInventorySortedInAscendingOrder;
        }
        List<Double> priceList=inventoryItemPrices.stream().map((element -> Double.parseDouble(element.getText().replaceAll("\\$","")))).toList();
        isInventorySortedInAscendingOrder= checkOrder(priceList).name().equalsIgnoreCase("ascending");

        logger.info("Successfully verified the order of inventory items");
        return isInventorySortedInAscendingOrder;
         }

         public  void verifyAndAcceptIfAnyAlertPresent(){
             if(isAlertPresent(driver)){
                 acceptAlert();
             }
         }
    // Generic method to check order
    protected <T extends Comparable<? super T>> Order checkOrder(List<T> list) {
        if (list == null || list.size() < 2) {
            return Order.ASCENDING;
        }

        boolean asc = true;
        boolean desc = true;

        for (int i = 0; i < list.size() - 1; i++) {
            int result = list.get(i).compareTo(list.get(i + 1));
            if (result < 0) desc = false; // It's increasing
            if (result > 0) asc = false;  // It's decreasing
        }

        if (asc) return Order.ASCENDING;
        if (desc) return Order.DESCENDING;
        return Order.NOT_SORTED;
    }
}