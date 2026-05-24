package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.WaitUtils;

public class ContactUsPage extends BaseClass {

    @FindBy(css = "input[data-qa='name']")
    private WebElement nameInput;

    @FindBy(css = "input[data-qa='email']")
    private WebElement emailInput;

    @FindBy(css = "input[data-qa='subject']")
    private WebElement subjectInput;

    @FindBy(css = "textarea[data-qa='message']")
    private WebElement messageArea;

    @FindBy(name = "upload_file")
    private WebElement uploadFileInput;

    @FindBy(css = "input[data-qa='submit-button']")
    private WebElement submitButton;

    @FindBy(xpath = "//div[contains(@class, 'status alert alert-success')]")
    private WebElement successAlert;

    public ContactUsPage(WebDriver driver) {
        super(driver);
    }

    public void fillContactForm(String name, String email, String subject, String message) {
        sendKeys(nameInput, name);
        sendKeys(emailInput, email);
        sendKeys(subjectInput, subject);
        sendKeys(messageArea, message);
    }

    public void uploadFile(String absoluteFilePath) {
        uploadFileInput.sendKeys(absoluteFilePath);
    }

    public void clickSubmit() {
        click(submitButton);
    }

    public void acceptAlert() {
        try {
            WaitUtils.waitForAlertToBePresent(driver);
            driver.switchTo().alert().accept();
        } catch (Exception e) {
            System.out.println("Alert not present or could not be accepted: " + e.getMessage());
        }
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            WaitUtils.waitForElementToBeVisible(driver, successAlert);
            return successAlert.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getSuccessAlertText() {
        return getText(successAlert);
    }
}
