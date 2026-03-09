package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutInfoPage extends BasePage {


    private Logger logger= LogManager.getLogger(CheckoutInfoPage.class);
    private final By firstName = By.id("first-name");
    private final By lastname = By.id("last-name");
    private final By zipcode = By.id("postal-code");
    private final By continueCheckout = By.id("continue");
    private final By cancelCheckout = By.id("cancel");
    private final By checkoutHeaderContainer = By.id("header_container");
    private final By error=By.cssSelector(".error-message-container.error");




    public CheckoutInfoPage(WebDriver driver) {
                super(driver);

    }

    public void fillCheckoutInfo(String fName,String lName,String zip) {
        logger.info("Filling checkout info page");

       type(firstName,fName);
        type(lastname,lName);
        type(zipcode,zip);
        logger.info("Successfully filled checkout info ");

    }

    public void continueCheckout() {
        logger.info("Continuing with checkout on CheckoutInfo page");
        click(continueCheckout);
        logger.info("Successfully clicked on continue button");


    }
    public String getValidationErrorsIfAny(){
        logger.info("Verifying if there are any errors on CheckoutInfoPage");
        String errorText="";
        if(!driver.findElements(error).isEmpty()) {
            errorText= waitForVisible(error).getAttribute("innerText");
        }

        logger.info("Successfully verified for errors");
        return errorText;
    }

    public void cancelCheckout() {
        logger.info("Cancelling checkout on CheckoutInfoPage");
        click(cancelCheckout);
        logger.info("Successfully clicked on CancelCheckout button");
    }

    public boolean isLoaded() {
        boolean isLoaded=false;
logger.info("Verifying if CheckoutInfo Page is loaded");

        isLoaded= getText(checkoutHeaderContainer).contains("Checkout: Your Information");
    logger.info("successfully verified the loading of CheckoutInfoPage");
    return isLoaded;
    }

}
