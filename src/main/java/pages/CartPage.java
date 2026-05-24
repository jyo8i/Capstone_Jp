package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartPage extends BaseClass {

    @FindBy(xpath = "//a[text()='Proceed To Checkout']")
    private WebElement proceedToCheckoutButton;

    @FindBy(id = "empty_cart")
    private WebElement emptyCartSpan;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartPageDisplayed() {
        return driver.getCurrentUrl().contains("/view_cart");
    }

    public boolean isProductInCart(String productId) {
        try {
            WebElement row = driver.findElement(By.id("product-" + productId));
            return isDisplayed(row);
        } catch (Exception e) {
            return false;
        }
    }

    public String getProductPrice(String productId) {
        WebElement priceEl = driver.findElement(By.xpath("//tr[@id='product-" + productId + "']//td[@class='cart_price']/p"));
        return getText(priceEl).trim();
    }

    public String getProductQuantity(String productId) {
        WebElement qtyEl = driver.findElement(By.xpath("//tr[@id='product-" + productId + "']//td[@class='cart_quantity']/button"));
        return getText(qtyEl).trim();
    }

    public String getProductTotalPrice(String productId) {
        WebElement totalEl = driver.findElement(By.xpath("//tr[@id='product-" + productId + "']//td[@class='cart_total']/p"));
        return getText(totalEl).trim();
    }

    public static int parseRupeeAmount(String priceText) {
        return Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
    }

    public boolean isLineTotalEqualToPriceTimesQuantity(String productId) {
        int unitPrice = parseRupeeAmount(getProductPrice(productId));
        int quantity = Integer.parseInt(getProductQuantity(productId));
        int lineTotal = parseRupeeAmount(getProductTotalPrice(productId));
        return lineTotal == unitPrice * quantity;
    }

    public void removeProductFromCart(String productId) {
        WebElement removeButton = driver.findElement(By.xpath("//tr[@id='product-" + productId + "']//a[@class='cart_quantity_delete']"));
        click(removeButton);
        
        // Wait brief time for DOM removal
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
    }

    public void clickProceedToCheckout() {
        click(proceedToCheckoutButton);
        utilities.WaitUtils.waitForUrlToContain(driver, "/checkout");
    }
}
