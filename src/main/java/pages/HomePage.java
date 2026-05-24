package pages;

import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BaseClass {

    @FindBy(xpath = "//a[contains(@href, '/') and text()=' Home']")
    private WebElement homeLink;

    @FindBy(css = "a[href='/products']")
    private WebElement productsLink;

    @FindBy(xpath = "//a[contains(@href, '/view_cart')]")
    private WebElement cartLink;

    @FindBy(css = "a[href='/login']")
    private WebElement signupLoginLink;

    @FindBy(css = "a[href='/contact_us']")
    private WebElement contactUsLink;

    @FindBy(css = "a[href='/logout']")
    private WebElement logoutLink;

    @FindBy(xpath = "//*[contains(text(),'Logged in as')]")
    private WebElement loggedInAsUserText;

    @FindBy(css = "a[href='/delete_account']")
    private WebElement deleteAccountLink;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void clickHome() {
        click(homeLink);
    }

    public void clickProducts() {
        click(productsLink);
    }

    public void clickCart() {
        click(cartLink);
    }

    public void clickSignupLogin() {
        click(signupLoginLink);
    }

    public void clickContactUs() {
        click(contactUsLink);
    }

    public void clickLogout() {
        click(logoutLink);
    }

    public void clickDeleteAccount() {
        click(deleteAccountLink);
    }

    public boolean isUserLoggedIn(String userName) {
        if (isDisplayed(loggedInAsUserText)) {
            String text = getText(loggedInAsUserText);
            return text.toLowerCase().contains(userName.toLowerCase());
        }
        return false;
    }

    public boolean isLogoutLinkVisible() {
        return isDisplayed(logoutLink);
    }
}
