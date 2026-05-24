package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.HomePage;
import pages.ProductPage;
import utilities.DriverFactory;

public class SearchSteps {
    private WebDriver driver;
    private HomePage homePage;
    private ProductPage productPage;

    private void initPages() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
            homePage = new HomePage(driver);
            productPage = new ProductPage(driver);
        }
    }

    @Given("User clicks on Products button")
    public void user_clicks_on_products_button() {
        initPages();
        homePage.clickProducts();
        if (!productPage.isAllProductsHeaderDisplayed()) {
            homePage.clickProducts();
        }
    }

    @Then("Verify user is on All Products page")
    public void verify_user_is_on_all_products_page() {
        initPages();
        Assert.assertTrue(productPage.isAllProductsHeaderDisplayed());
    }

    @When("User searches for product keyword {string}")
    public void user_searches_for_product_keyword(String keyword) {
        initPages();
        productPage.searchProduct(keyword);
    }

    @Then("Verify {string} header is visible")
    public void verify_header_is_visible(String headerText) {
        initPages();
        if (headerText.equals("Searched Products")) {
            Assert.assertTrue(productPage.isSearchedProductsHeaderDisplayed());
        }
    }

    @When("User clicks on View Product for the first product")
    public void user_clicks_on_view_product_for_the_first_product() {
        initPages();
        productPage.viewDetailsOfFirstProduct();
    }

    @Then("Verify product details page is visible")
    public void verify_product_details_page_is_visible() {
        initPages();
        Assert.assertTrue(driver.getCurrentUrl().contains("/product_details/"));
    }

    @Then("Verify product name, category, price, availability, condition, and brand are displayed")
    public void verify_product_name_category_price_availability_condition_and_brand_are_displayed() {
        initPages();
        Assert.assertFalse(productPage.getProductName().isEmpty(), "Product name is empty!");
        Assert.assertTrue(productPage.getProductCategory().contains("Category"), "Category info is missing!");
        Assert.assertTrue(productPage.getProductPrice().contains("Rs."), "Price info is missing!");
        Assert.assertTrue(productPage.getProductAvailability().contains("Availability"), "Availability info is missing!");
        Assert.assertTrue(productPage.getProductCondition().contains("Condition"), "Condition info is missing!");
        Assert.assertTrue(productPage.getProductBrand().contains("Brand"), "Brand info is missing!");
    }

    @When("User clicks on Women category in the left sidebar")
    public void user_clicks_on_women_category_in_the_left_sidebar() {
        initPages();
        productPage.expandWomenCategory();
    }

    @When("User clicks on Dress subcategory link")
    public void user_clicks_on_dress_subcategory_link() {
        initPages();
        productPage.clickWomenDressSubcategory();
    }

    @Then("Verify that the category page heading is {string}")
    public void verify_that_the_category_page_heading_is(String expectedHeading) {
        initPages();
        Assert.assertEquals(productPage.getCategoryTitleHeader().toUpperCase(), expectedHeading.toUpperCase());
    }
}
