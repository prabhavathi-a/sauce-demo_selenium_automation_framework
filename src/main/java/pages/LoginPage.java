package pages;

import base.BasePage;
import driver.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.NoSuchElementException;

public class LoginPage extends BasePage {

    private static final Logger logger= LogManager.getLogger(LoginPage.class);

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");
    private final By errorMessageContainer=By.cssSelector(".error-message-container.error");
    private final By errorMessage=By.className("error-button");


    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String user, String pass) {
        logger.info("Entering login information");
        type(username,user);
        type(password,pass);
        click(loginBtn);
        logger.info("Successfully entered login information and clicked on login button");
    }

    public boolean verifyIfThereIsLoginError(){
        logger.info(("Verifying login errors"));

        FluentWait<WebDriver> fluentWait=new FluentWait<>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofMillis(200)).ignoring(NoSuchElementException.class);
        logger.info("successfully instantiated fluent wait");
        fluentWait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageContainer));
        logger.info("Successfully verified login errors");
        return !getElements(errorMessageContainer).isEmpty();
    }

    public String getErrorMessage(){
        logger.info("Getting login error messages");
        String errorMsgs="";
        if (verifyIfThereIsLoginError()){

            errorMsgs= waitForVisible(errorMessageContainer).getAttribute("innerText");
        }
        return errorMsgs;
    }
}