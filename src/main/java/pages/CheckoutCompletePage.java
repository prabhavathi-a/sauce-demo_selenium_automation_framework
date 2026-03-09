package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage {

    private Logger logger= LogManager.getLogger(CheckoutCompletePage.class);
    private final By checkoutConfirmationMsg = By.className("complete-header");
    private final By checkoutHeaderContainer = By.id("header_container");


    public CheckoutCompletePage(WebDriver driver){
        super(driver);
    }
    public String getCheckoutCompletionStatusMessage() {
        String completionMsg="";
        logger.info("Getting checkout completion message");
        completionMsg= getText(checkoutConfirmationMsg);
        logger.info("successfully got checkout completion messsage");
        return completionMsg;
    }

    public boolean isLoaded() {
        boolean isLoaded=false;
        logger.info("Verifying if CheckoutCompletionPage is loaded");
        isLoaded= getText(checkoutHeaderContainer).contains("Checkout: Complete!");
        logger.info("Successfully verified the loading of CheckoutCompletionPage");
        return isLoaded;
    }
}
