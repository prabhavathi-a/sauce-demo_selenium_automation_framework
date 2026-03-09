package base;

import driver.DriverFactory;
import driver.DriverManager;
import listeners.TestListener;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import java.time.Duration;

@Listeners(TestListener.class)
public class BaseTest {

    protected static final Logger logger =
            LogManager.getLogger(BaseTest.class);
    protected WebDriver driver;


    @BeforeMethod
    public void setUp() {
       DriverFactory.initDriver("chrome");
        driver=DriverManager.getDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }


}