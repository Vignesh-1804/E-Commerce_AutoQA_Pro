package listeners;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ExtentManager;
import utils.ScreenshotUtils;

import java.lang.reflect.Field;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {

        ExtentManager.getReportInstance()
                .createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentManager.getReportInstance()
                .createTest(result.getName())
                .log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        try {

            Object currentClass =
                    result.getInstance();

            Field driverField =
                    currentClass.getClass()
                            .getSuperclass()
                            .getDeclaredField("driver");

            driverField.setAccessible(true);

            WebDriver driver =
                    (WebDriver) driverField
                            .get(currentClass);

            String path =
                    ScreenshotUtils.captureScreenshot(
                            driver,
                            result.getName());

            ExtentManager.getReportInstance()
                    .createTest(result.getName())
                    .fail(result.getThrowable())
                    .addScreenCaptureFromPath(path);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentManager.getReportInstance()
                .flush();
    }
}