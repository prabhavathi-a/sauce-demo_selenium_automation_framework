package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutOverviewPage extends BasePage {


    private final By finishCheckout = By.id("finish");
    private final By cancelCheckout=By.cssSelector("btn.btn_secondary.back.btn_medium.cart_cancel_link");
    private final By checkoutHeaderContainer = By.id("header_container");
    private Logger logger= LogManager.getLogger(CheckoutOverviewPage.class);

    public CheckoutOverviewPage(WebDriver driver){
        super(driver);
    }
    public void finishCheckout() {
logger.info("Continuing with finish checkout");
        click(finishCheckout);
        logger.info("Finished checkout");

    }
    public void cancelCheckout(){
        logger.info("Cancelling checkout");
        click(cancelCheckout);
        logger.info("Cancelled checkout");

    }

    public boolean isLoaded() {
        boolean isLoaded=false;
logger.info("verifying if CheckoutOverview Page is loaded");
WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
wait.until(ExpectedConditions.invisibilityOfElementWithText(checkoutHeaderContainer,"Checkout: Overview"));
        isLoaded= getText(checkoutHeaderContainer).contains("Checkout: Overview");
        logger.info("Successfully navigated to CheckoutOverview page");
        return isLoaded;
    }

}
