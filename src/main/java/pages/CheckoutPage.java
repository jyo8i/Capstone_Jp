package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import pages.CartPage;
import utilities.WaitUtils;
import java.util.List;

public class CheckoutPage extends BaseClass {

    // --- Address Locators ---
    @FindBy(id = "address_delivery")
    private WebElement deliveryAddressBlock;

    // --- Message and Place Order ---
    @FindBy(css = "textarea[name='message']")
    private WebElement messageTextArea;

    @FindBy(xpath = "//a[text()='Place Order']")
    private WebElement placeOrderButton;

    // --- Payment Details ---
    @FindBy(name = "name_on_card")
    private WebElement nameOnCardInput;

    @FindBy(name = "card_number")
    private WebElement cardNumberInput;

    @FindBy(name = "cvc")
    private WebElement cvcInput;

    @FindBy(name = "expiry_month")
    private WebElement expiryMonthInput;

    @FindBy(name = "expiry_year")
    private WebElement expiryYearInput;

    @FindBy(id = "submit")
    private WebElement payAndConfirmOrderButton;

    // --- Success Details ---
    @FindBy(xpath = "//h2[@data-qa='order-placed']/b")
    private WebElement orderPlacedHeader;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // --- Action Methods ---

    public String getDeliveryAddressBlockText() {
        return getText(deliveryAddressBlock);
    }

    public void enterMessage(String message) {
        sendKeys(messageTextArea, message);
    }

    public void clickPlaceOrder() {
        click(placeOrderButton);
    }

    public void enterPaymentDetails(String name, String cardNum, String cvc, String expMonth, String expYear) {
        sendKeys(nameOnCardInput, name);
        sendKeys(cardNumberInput, cardNum);
        sendKeys(cvcInput, cvc);
        sendKeys(expiryMonthInput, expMonth);
        sendKeys(expiryYearInput, expYear);
    }

    public void clickPayAndConfirmOrder() {
        click(payAndConfirmOrderButton);
    }

    public boolean isOrderPlacedHeaderDisplayed() {
        return isDisplayed(orderPlacedHeader);
    }

    public void waitForCheckoutPage() {
        WaitUtils.waitForUrlToContain(driver, "/checkout");
    }

    public boolean isOrderReviewSectionDisplayed() {
        waitForCheckoutPage();
        try {
            return driver.getPageSource().toLowerCase().contains("review your order");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean areOrderReviewProductsListed() {
        waitForCheckoutPage();
        try {
            WaitUtils.waitForElementToBeVisible(driver, By.id("cart_info"));
            List<WebElement> descriptions = driver.findElements(
                    By.xpath("//table[@id='cart_info']//td[@class='cart_description']"));
            if (!descriptions.isEmpty()) {
                return true;
            }
            return getOrderReviewGrandTotalFromLines() > 0;
        } catch (Exception e) {
            return getOrderReviewGrandTotalFromLines() > 0;
        }
    }

    public int getOrderReviewGrandTotalFromLines() {
        List<WebElement> lineTotals = driver.findElements(
                By.xpath("//table[@id='cart_info']//td[@class='cart_total']/p"));
        int sum = 0;
        for (WebElement lineTotal : lineTotals) {
            sum += CartPage.parseRupeeAmount(getText(lineTotal));
        }
        return sum;
    }

    public int getDisplayedOrderReviewGrandTotal() {
        List<WebElement> candidates = driver.findElements(
                By.xpath("//*[contains(normalize-space(),'Total Amount')]/following::*[contains(text(),'Rs.')][1]"));
        if (!candidates.isEmpty()) {
            return CartPage.parseRupeeAmount(getText(candidates.get(0)));
        }
        return getOrderReviewGrandTotalFromLines();
    }
}
