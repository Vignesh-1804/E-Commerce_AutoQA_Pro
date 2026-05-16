package base;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {

    protected WebDriver driver;

    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10));
    }

    public void click(WebElement element) {

        wait.until(
                ExpectedConditions
                        .elementToBeClickable(element));

        element.click();
    }

    public void type(WebElement element,
                     String text) {

        wait.until(
                ExpectedConditions
                        .visibilityOf(element));

        element.clear();

        element.sendKeys(text);
    }

    public String getText(WebElement element) {

        return wait.until(
                        ExpectedConditions
                                .visibilityOf(element))
                .getText();
    }

    public void scrollToElement(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                element);
    }

    public void jsClick(
            WebElement element) {

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                element);
    }
}