package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    private Logger logger= LogManager.getLogger(BasePage.class);
private static final int DEFAULT_TIMEOUT=10;
    public BasePage(){

    }
    public BasePage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    public boolean isAlertPresent(WebDriver driver) {
        logger.info("Verify if there is any alert on page");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // Set timeout
            wait.until(ExpectedConditions.alertIsPresent());
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    public void acceptAlert(){
        logger.info("Accepting the alert");
        driver.switchTo().alert().accept();
            }

    public void dismissAlert(){
        logger.info("Dismissing the alert");
        driver.switchTo().alert().dismiss();
    }

    public void getAlertText(){
        logger.info("Getting alert text");
        String alertText=driver.switchTo().alert().getText();
        logger.info("Alert present with text {}",alertText);
    }

    protected WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    protected WebElement waitForVisibleOfElement(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected void click(By locator) {
        waitForClickable(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitForVisible(locator).getText();
    }
    protected String getText(WebElement element) {
        return (waitForVisibleOfElement(element)).getText();
    }


    // --- Frequently Used Utilities ---

    protected boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    protected void selectByVisibleText(By locator, String text) {
        WebElement dropdown = waitForVisible(locator);
        new Select(dropdown).selectByVisibleText(text);
    }

    protected void hover(By locator) {
        WebElement element = waitForVisible(locator);
        new Actions(driver)
                .moveToElement(element)
                .perform();
    }
    protected String getCurrentURL(){
return driver.getCurrentUrl();
    }
    protected List<WebElement> getElements(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }
}
