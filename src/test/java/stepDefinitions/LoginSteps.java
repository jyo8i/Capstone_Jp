package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.HomePage;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.DriverFactory;
import utilities.TestDataStore;

public class LoginSteps {
    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private static String dynamicEmail;
    private static String dynamicName;

    private void initPages() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
            homePage = new HomePage(driver);
            loginPage = new LoginPage(driver);
        }
    }

    @Given("User navigates to the home page")
    public void user_navigates_to_the_home_page() {
        initPages();
        driver.get(ConfigReader.getProperty("url"));
    }

    @Given("User clicks on Signup \\/ Login button")
    public void user_clicks_on_signup_login_button() {
        initPages();
        homePage.clickSignupLogin();
    }

    @When("User enters name and a unique email address for signup")
    public void user_enters_name_and_a_unique_email_address_for_signup() {
        initPages();
        dynamicName = "User_" + System.currentTimeMillis();
        dynamicEmail = "test_user_" + System.currentTimeMillis() + "@gmail.com";
        loginPage.enterSignupDetails(dynamicName, dynamicEmail);
    }

    @When("User enters name {string} and a unique email address for signup")
    public void user_enters_name_and_a_unique_email_for_signup(String name) {
        initPages();
        dynamicName = name;
        dynamicEmail = "test_user_" + System.currentTimeMillis() + "@gmail.com";
        loginPage.enterSignupDetails(dynamicName, dynamicEmail);
    }

    @When("User clicks Signup button")
    public void user_clicks_signup_button() {
        initPages();
        loginPage.clickSignup();
    }

    @When("User submits signup form with empty name and email")
    public void user_submits_signup_form_with_empty_name_and_email() {
        initPages();
        loginPage.submitEmptySignup();
    }

    @Then("Verify signup form validation is displayed for required fields")
    public void verify_signup_form_validation_is_displayed_for_required_fields() {
        initPages();
        Assert.assertTrue(loginPage.isOnLoginPage(), "User should remain on login/signup page!");
        Assert.assertTrue(loginPage.isSignupNameFieldValidationShown(), "Signup name validation not shown!");
        Assert.assertTrue(loginPage.isSignupEmailFieldValidationShown(), "Signup email validation not shown!");
    }

    @When("User submits login form with empty email and password")
    public void user_submits_login_form_with_empty_email_and_password() {
        initPages();
        loginPage.submitEmptyLogin();
    }

    @Then("Verify login form validation is displayed for required fields")
    public void verify_login_form_validation_is_displayed_for_required_fields() {
        initPages();
        Assert.assertTrue(loginPage.isOnLoginPage(), "User should remain on login page!");
        Assert.assertTrue(loginPage.isLoginEmailFieldValidationShown(), "Login email validation not shown!");
        Assert.assertTrue(loginPage.isLoginPasswordFieldValidationShown(), "Login password validation not shown!");
    }

    @When("User clicks Create Account button without filling required fields")
    public void user_clicks_create_account_button_without_filling_required_fields() {
        initPages();
        loginPage.clickCreateAccountWithoutRequiredDetails();
    }

    @Then("Verify registration form validation is displayed for first name field")
    public void verify_registration_form_validation_is_displayed_for_first_name_field() {
        initPages();
        Assert.assertTrue(driver.getCurrentUrl().contains("/signup"), "User should remain on account details page!");
        Assert.assertTrue(loginPage.isFirstNameFieldValidationShown(), "First name validation not shown!");
    }

    @Then("User should be redirected to the account creation form page")
    public void user_should_be_redirected_to_the_account_creation_form_page() {
        initPages();
        Assert.assertTrue(driver.getCurrentUrl().contains("/signup"));
    }

    @When("User fills the registration form details with {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
    public void user_fills_the_registration_form_details(String title, String pwd, String day, String month, String year,
                                                         String fn, String ln, String company, String address,
                                                         String country, String state, String city, String zip, String mobile) {
        initPages();
        loginPage.fillRegistrationForm(title, pwd, day, month, year, fn, ln, company, address, country, state, city, zip, mobile);
    }

    @When("User clicks Create Account button")
    public void user_clicks_create_account_button() {
        initPages();
        loginPage.clickCreateAccount();
    }

    @Then("Verify {string} message is displayed")
    public void verify_message_is_displayed(String expectedMsg) {
        initPages();
        if (expectedMsg.equals("ACCOUNT CREATED!")) {
            Assert.assertTrue(loginPage.isAccountCreatedDisplayed());
            persistRegisteredUser();
        } else if (expectedMsg.equals("ACCOUNT DELETED!")) {
            Assert.assertTrue(loginPage.isAccountDeletedDisplayed());
            TestDataStore.clear();
        }
    }

    @Then("User clicks Continue button")
    public void user_clicks_continue_button() {
        initPages();
        loginPage.clickContinue();
        persistRegisteredUser();
    }

    @Then("Verify user is logged in as the registered name")
    public void verify_user_is_logged_in_as_the_registered_name() {
        initPages();
        String nameToVerify = dynamicName != null ? dynamicName : TestDataStore.getRegisteredName();
        driver.get(ConfigReader.getProperty("url"));
        homePage = new HomePage(driver);
        Assert.assertTrue(homePage.isUserLoggedIn(nameToVerify),
                "Expected logged-in user: " + nameToVerify);
    }

    @When("User clicks Delete Account button")
    public void user_clicks_delete_account_button() {
        initPages();
        driver.get(ConfigReader.getProperty("url"));
        homePage = new HomePage(driver);
        homePage.clickDeleteAccount();
    }

    @Given("User has registered a test account with password {string}")
    public void user_has_registered_a_test_account_with_password(String password) {
        initPages();
        if (!TestDataStore.hasRegisteredUser()) {
            registerNewAccount("Capstone Tester", password);
        } else {
            dynamicName = TestDataStore.getRegisteredName();
            dynamicEmail = TestDataStore.getRegisteredEmail();
        }
    }

    @When("User enters name {string} and the registered unique email for signup")
    public void user_enters_name_and_the_registered_unique_email_for_signup(String name) {
        initPages();
        String email = TestDataStore.hasRegisteredUser()
                ? TestDataStore.getRegisteredEmail()
                : dynamicEmail;
        Assert.assertNotNull(email, "No registered email found. Run registration scenario first.");
        loginPage.enterSignupDetails(name, email);
    }

    @When("User enters the registered unique email and password {string} for login")
    public void user_enters_the_registered_unique_email_and_password_for_login(String password) {
        initPages();
        String email = TestDataStore.hasRegisteredUser()
                ? TestDataStore.getRegisteredEmail()
                : dynamicEmail;
        Assert.assertNotNull(email, "No registered email found. Register an account before login.");
        loginPage.login(email, password);
    }

    @Then("Verify signup error message {string} is displayed")
    public void verify_signup_error_message_is_displayed(String expectedError) {
        initPages();
        Assert.assertEquals(loginPage.getSignupErrorMessage(), expectedError);
    }

    @When("User clicks Login button")
    public void user_clicks_login_button() {
        initPages();
    }

    @When("User enters invalid email {string} and password {string} for login")
    public void user_enters_invalid_email_and_password_for_login(String email, String password) {
        initPages();
        loginPage.login(email, password);
    }

    @Then("Verify login error message {string} is displayed")
    public void verify_login_error_message_is_displayed(String expectedError) {
        initPages();
        Assert.assertEquals(loginPage.getLoginErrorMessage(), expectedError);
    }

    @When("User clicks Logout button")
    public void user_clicks_logout_button() {
        initPages();
        homePage.clickLogout();
    }

    @Then("Verify user is redirected to the login page")
    public void verify_user_is_redirected_to_the_login_page() {
        initPages();
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    private void registerNewAccount(String signupName, String password) {
        driver.get(ConfigReader.getProperty("url"));
        homePage.clickSignupLogin();
        dynamicName = signupName;
        dynamicEmail = "capstone_user_" + System.currentTimeMillis() + "@gmail.com";
        loginPage.enterSignupDetails(dynamicName, dynamicEmail);
        loginPage.clickSignup();
        loginPage.fillRegistrationForm("Mr.", password, "21", "May", "1995",
                signupName, "Doe", "Acme Corp", "123 Main St", "United States",
                "New York", "New York City", "10001", "1234567890");
        loginPage.clickCreateAccount();
        loginPage.clickContinue();
        TestDataStore.saveRegisteredUser(dynamicName, dynamicEmail);
    }

    private void persistRegisteredUser() {
        if (dynamicName != null && dynamicEmail != null) {
            TestDataStore.saveRegisteredUser(dynamicName, dynamicEmail);
        }
    }
}
