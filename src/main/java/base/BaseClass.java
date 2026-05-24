package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;
import utilities.WaitUtils;

public class BaseClass {
    protected WebDriver driver;

    public BaseClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void removeAds() {
        try {
            ((JavascriptExecutor) driver).executeScript(
                "var elements = document.querySelectorAll('iframe[id^=\"aswift\"], iframe[name^=\"aswift\"], ins.adsbygoogle, div[id^=\"google_ads\"], iframe[src*=\"googleadservices\"], div[id^=\"google_image_div\"]');" +
                "for (var i = 0; i < elements.length; i++) {" +
                "    elements[i].remove();" +
                "}"
            );
        } catch (Exception e) {
            // Ignore
        }
    }

    protected void click(WebElement element) {
        removeAds();
        WaitUtils.waitForElementToBeClickable(driver, element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            System.out.println("Click intercepted by overlay/ad. Retrying via JavaScript click...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    protected void sendKeys(WebElement element, String text) {
        removeAds();
        WaitUtils.waitForElementToBeVisible(driver, element);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(WebElement element) {
        return WaitUtils.waitForElementToBeVisible(driver, element).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return WaitUtils.waitForElementToBeVisible(driver, element).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
