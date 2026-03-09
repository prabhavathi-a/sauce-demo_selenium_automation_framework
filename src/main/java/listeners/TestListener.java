package listeners;

import ai.FailureAnalysisService;
import driver.DriverFactory;
import driver.DriverManager;
import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtil;

import java.io.ByteArrayInputStream;

public class TestListener implements ITestListener {

    private static final Logger logger= LogManager.getLogger(TestListener.class);

    @Override
    public void onTestFailure(ITestResult result) {

//        String testName = result.getName();


        Throwable throwable = result.getThrowable();

        String testName = result.getName();
        String errorMessage = throwable.getMessage();
        String stackTrace = throwable.toString();

        String currentUrl = DriverManager.getDriver().getCurrentUrl();


        Allure.addAttachment("Failed Test Screenshot","image/png", new ByteArrayInputStream(ScreenshotUtil.captureScreenshot()),".png");


//        String aiResponse = FailureAnalysisService.analyzeFailures(prompt);

//        logger.error("AI Root Cause Analysis:\n{}", aiResponse);
    }
}