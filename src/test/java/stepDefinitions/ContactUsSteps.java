package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.ContactUsPage;
import pages.HomePage;
import utilities.DriverFactory;
import java.io.File;

public class ContactUsSteps {
    private WebDriver driver;
    private HomePage homePage;
    private ContactUsPage contactUsPage;

    private void initPages() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
            homePage = new HomePage(driver);
            contactUsPage = new ContactUsPage(driver);
        }
    }

    @Given("User clicks on Contact us button")
    public void user_clicks_on_contact_us_button() {
        initPages();
        homePage.clickContactUs();
    }

    @When("User fills the contact form with name {string}, email {string}, subject {string}, and message {string}")
    public void user_fills_the_contact_form(String name, String email, String subject, String msg) {
        initPages();
        contactUsPage.fillContactForm(name, email, subject, msg);
    }

    @When("User uploads a sample test file")
    public void user_uploads_a_sample_test_file() {
        initPages();
        String relativePath = "src/test/resources/sample.txt";
        File file = new File(relativePath);
        String absolutePath = file.getAbsolutePath();
        contactUsPage.uploadFile(absolutePath);
    }

    @When("User clicks Contact Us Submit button")
    public void user_clicks_contact_us_submit_button() {
        initPages();
        contactUsPage.clickSubmit();
    }

    @When("User accepts the confirmation browser popup alert")
    public void user_accepts_the_confirmation_browser_popup_alert() {
        initPages();
        contactUsPage.acceptAlert();
    }

    @Then("Verify contact form success message {string} is displayed")
    public void verify_contact_form_success_message_is_displayed(String expectedMsg) {
        initPages();
        Assert.assertTrue(contactUsPage.isSuccessMessageDisplayed(), "Contact form success message is not displayed!");
        Assert.assertTrue(contactUsPage.getSuccessAlertText().contains(expectedMsg), "Contact form success message text doesn't match!");
    }
}
