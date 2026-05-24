package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class LoginPage extends BaseClass {

    // --- Login Form Locators ---
    @FindBy(css = "input[data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(css = "input[data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(css = "button[data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//form[@action='/login']/p")
    private WebElement loginErrorMessage;

    // --- Signup Form Locators ---
    @FindBy(css = "input[data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(xpath = "//form[@action='/signup']//p[contains(@style,'color: red')]")
    private WebElement signupErrorMessage;

    // --- Registration Form Page Details ---
    @FindBy(id = "id_gender1")
    private WebElement genderMrRadio;

    @FindBy(id = "id_gender2")
    private WebElement genderMrsRadio;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "days")
    private WebElement daysSelect;

    @FindBy(id = "months")
    private WebElement monthsSelect;

    @FindBy(id = "years")
    private WebElement yearsSelect;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement optinCheckbox;

    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "company")
    private WebElement companyInput;

    @FindBy(id = "address1")
    private WebElement address1Input;

    @FindBy(id = "address2")
    private WebElement address2Input;

    @FindBy(id = "country")
    private WebElement countrySelect;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberInput;

    @FindBy(css = "button[data-qa='create-account']")
    private WebElement createAccountButton;

    @FindBy(xpath = "//h2[@data-qa='account-created']/b")
    private WebElement accountCreatedHeader;

    @FindBy(css = "a[data-qa='continue-button']")
    private WebElement continueButton;
    
    // --- Account Deleted ---
    @FindBy(xpath = "//h2[@data-qa='account-deleted']/b")
    private WebElement accountDeletedHeader;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // --- Action Methods ---
    
    public void login(String email, String password) {
        sendKeys(loginEmailInput, email);
        sendKeys(loginPasswordInput, password);
        click(loginButton);
    }

    public void enterSignupDetails(String name, String email) {
        sendKeys(signupNameInput, name);
        sendKeys(signupEmailInput, email);
    }

    public void clickSignup() {
        click(signupButton);
    }

    public void submitEmptySignup() {
        signupNameInput.clear();
        signupEmailInput.clear();
        click(signupButton);
    }

    public void submitEmptyLogin() {
        loginEmailInput.clear();
        loginPasswordInput.clear();
        click(loginButton);
    }

    public boolean isSignupNameFieldValidationShown() {
        String message = signupNameInput.getDomProperty("validationMessage");
        return message != null && !message.trim().isEmpty();
    }

    public boolean isSignupEmailFieldValidationShown() {
        String message = signupEmailInput.getDomProperty("validationMessage");
        return message != null && !message.trim().isEmpty();
    }

    public boolean isLoginEmailFieldValidationShown() {
        String message = loginEmailInput.getDomProperty("validationMessage");
        return message != null && !message.trim().isEmpty();
    }

    public boolean isLoginPasswordFieldValidationShown() {
        String message = loginPasswordInput.getDomProperty("validationMessage");
        return message != null && !message.trim().isEmpty();
    }

    public void clickCreateAccountWithoutRequiredDetails() {
        firstNameInput.clear();
        click(createAccountButton);
    }

    public boolean isFirstNameFieldValidationShown() {
        String message = firstNameInput.getDomProperty("validationMessage");
        return message != null && !message.trim().isEmpty();
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("/login");
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }

    public String getSignupErrorMessage() {
        return getText(signupErrorMessage);
    }

    public void fillRegistrationForm(String title, String password, String day, String month, String year,
                                     String firstName, String lastName, String company, String address, 
                                     String country, String state, String city, String zipcode, String mobile) {
        
        if (title.equalsIgnoreCase("Mr.")) {
            click(genderMrRadio);
        } else {
            click(genderMrsRadio);
        }
        
        sendKeys(passwordInput, password);
        
        new Select(daysSelect).selectByValue(day);
        new Select(monthsSelect).selectByVisibleText(month);
        new Select(yearsSelect).selectByValue(year);
        
        click(newsletterCheckbox);
        click(optinCheckbox);
        
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(companyInput, company);
        sendKeys(address1Input, address);
        
        new Select(countrySelect).selectByVisibleText(country);
        
        sendKeys(stateInput, state);
        sendKeys(cityInput, city);
        sendKeys(zipcodeInput, zipcode);
        sendKeys(mobileNumberInput, mobile);
    }

    public void clickCreateAccount() {
        click(createAccountButton);
    }

    public boolean isAccountCreatedDisplayed() {
        return isDisplayed(accountCreatedHeader);
    }

    public void clickContinue() {
        click(continueButton);
    }

    public boolean isAccountDeletedDisplayed() {
        return isDisplayed(accountDeletedHeader);
    }
}
