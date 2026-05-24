package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class WaitUtils {
    private static int getTimeout() {
        String explicitWait = ConfigReader.getProperty("explicit.wait");
        return (explicitWait != null) ? Integer.parseInt(explicitWait) : 15;
    }

    public static WebElement waitForElementToBeVisible(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForElementToBeVisible(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForElementToBeClickable(WebDriver driver, WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public static WebElement waitForElementToBeClickable(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForTextToBePresentInElement(WebDriver driver, WebElement element, String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public static void waitForAlertToBePresent(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        wait.until(ExpectedConditions.alertIsPresent());
    }

    public static void waitForUrlToContain(WebDriver driver, String urlPart) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(getTimeout()));
        wait.until(ExpectedConditions.urlContains(urlPart));
    }
}
