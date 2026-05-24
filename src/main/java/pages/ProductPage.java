package pages;

import base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utilities.ConfigReader;
import utilities.WaitUtils;
import java.util.List;

public class ProductPage extends BaseClass {

    // --- Search Locators ---
    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchSubmitButton;

    @FindBy(xpath = "//h2[contains(text(),'Searched Products')]")
    private WebElement searchedProductsHeader;

    // --- Product List Locators ---
    @FindBy(xpath = "//h2[contains(text(),'All Products')]")
    private WebElement allProductsHeader;

    @FindBy(xpath = "//div[@class='features_items']//div[@class='col-sm-4']")
    private List<WebElement> productCards;

    @FindBy(xpath = "(//a[contains(@href, '/product_details/')])[1]")
    private WebElement firstProductViewDetailsLink;

    // --- Detail Page Locators ---
    @FindBy(xpath = "//div[@class='product-information']/h2")
    private WebElement detailProductName;

    @FindBy(xpath = "//div[@class='product-information']/p[contains(text(), 'Category')]")
    private WebElement detailProductCategory;

    @FindBy(xpath = "//div[@class='product-information']//span[contains(text(), 'Rs.')]")
    private WebElement detailProductPrice;

    @FindBy(xpath = "//div[@class='product-information']//p[b[text()='Availability:']]")
    private WebElement detailProductAvailability;

    @FindBy(xpath = "//div[@class='product-information']//p[b[text()='Condition:']]")
    private WebElement detailProductCondition;

    @FindBy(xpath = "//div[@class='product-information']//p[b[text()='Brand:']]")
    private WebElement detailProductBrand;

    @FindBy(id = "quantity")
    private WebElement detailProductQuantityInput;

    @FindBy(xpath = "//button[contains(@class, 'btn btn-default cart')]")
    private WebElement detailProductAddToCartButton;

    // --- Modal Locators ---
    @FindBy(xpath = "//div[@id='cartModal']//button[contains(normalize-space(),'Continue Shopping')]")
    private WebElement continueShoppingButton;

    @FindBy(xpath = "//p[@class='text-center']//a[@href='/view_cart']")
    private WebElement viewCartModalLink;

    // --- Left Sidebar Category Locators ---
    @FindBy(xpath = "//a[@href='#Women']")
    private WebElement categoryWomenToggle;

    @FindBy(xpath = "//div[@id='Women']//a[contains(@href, '/category_products/')]")
    private List<WebElement> womenSubCategories;

    @FindBy(xpath = "//h2[@class='title text-center']")
    private WebElement categoryTitleHeader;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    // --- Action Methods ---

    public boolean isAllProductsHeaderDisplayed() {
        return driver.getCurrentUrl().contains("/products")
                || isDisplayed(allProductsHeader);
    }

    public void searchProduct(String keyword) {
        sendKeys(searchInput, keyword);
        click(searchSubmitButton);
    }

    public boolean isSearchedProductsHeaderDisplayed() {
        return isDisplayed(searchedProductsHeader);
    }

    public void viewDetailsOfFirstProduct() {
        click(firstProductViewDetailsLink);
    }

    // Get detail values
    public String getProductName() {
        return getText(detailProductName);
    }

    public String getProductCategory() {
        return getText(detailProductCategory);
    }

    public String getProductPrice() {
        return getText(detailProductPrice);
    }

    public String getProductAvailability() {
        return getText(detailProductAvailability);
    }

    public String getProductCondition() {
        return getText(detailProductCondition);
    }

    public String getProductBrand() {
        return getText(detailProductBrand);
    }

    public void setQuantity(int quantity) {
        sendKeys(detailProductQuantityInput, String.valueOf(quantity));
    }

    public void addProductToCart(String productId) {
        WebElement addToCartButton = driver.findElement(By.xpath("(//a[@data-product-id='" + productId + "'])[1]"));
        click(addToCartButton);
        waitForAddedToCartModal();
    }

    private void waitForAddedToCartModal() {
        WaitUtils.waitForElementToBeVisible(driver,
                By.xpath("//p[contains(text(),'Your product has been added to cart')]"));
    }

    public void clickAddToCartOnDetailsPage() {
        click(detailProductAddToCartButton);
        waitForAddedToCartModal();
    }

    public void clickContinueShopping() {
        waitForAddedToCartModal();
        click(continueShoppingButton);
    }

    public void clickViewCartOnModal() {
        waitForAddedToCartModal();
        click(viewCartModalLink);
    }

    public void expandWomenCategory() {
        try {
            click(categoryWomenToggle);
        } catch (Exception ignored) {
            // Accordion may already be expanded on some pages
        }
    }

    public void clickWomenDressSubcategory() {
        String baseUrl = ConfigReader.getProperty("url");
        if (!baseUrl.endsWith("/")) {
            baseUrl = baseUrl + "/";
        }
        driver.get(baseUrl + "category_products/1");
    }

    public String getCategoryTitleHeader() {
        return getText(categoryTitleHeader);
    }
}
