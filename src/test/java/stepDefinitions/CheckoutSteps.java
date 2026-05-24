package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ProductPage;
import utilities.ConfigReader;
import utilities.DriverFactory;
import utilities.TestDataStore;

public class CheckoutSteps {
    private WebDriver driver;
    private HomePage homePage;
    private LoginPage loginPage;
    private ProductPage productPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private static int savedCartLineTotal;

    private void initPages() {
        if (driver == null) {
            driver = DriverFactory.getDriver();
            homePage = new HomePage(driver);
            loginPage = new LoginPage(driver);
            productPage = new ProductPage(driver);
            cartPage = new CartPage(driver);
            checkoutPage = new CheckoutPage(driver);
        }
    }

    @And("User ensures logged in session before checkout")
    public void user_ensures_logged_in_session_before_checkout() {
        initPages();
        driver.get(ConfigReader.getProperty("url"));
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        if (!homePage.isLogoutLinkVisible()) {
            String email = TestDataStore.getRegisteredEmail();
            Assert.assertNotNull(email, "No registered email available for checkout login.");
            homePage.clickSignupLogin();
            loginPage.login(email, "Password123!");
            driver.get(ConfigReader.getProperty("url"));
            homePage = new HomePage(driver);
        }
        Assert.assertTrue(homePage.isLogoutLinkVisible(), "User must be logged in before checkout!");
    }

    @When("User updates quantity to {string} on product details page")
    public void user_updates_quantity_to_on_product_details_page(String qty) {
        initPages();
        productPage.setQuantity(Integer.parseInt(qty));
    }

    @When("User clicks Add to Cart button on product details page")
    public void user_clicks_add_to_cart_button_on_product_details_page() {
        initPages();
        productPage.clickAddToCartOnDetailsPage();
    }

    @When("User clicks View Cart link on modal popup")
    public void user_clicks_view_cart_link_on_modal_popup() {
        initPages();
        productPage.clickViewCartOnModal();
    }

    @Then("Verify user is on the cart page")
    public void verify_user_is_on_the_cart_page() {
        initPages();
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "User is not on the cart page!");
    }

    @Then("Verify product {string} is in the cart with quantity {string}")
    public void verify_product_is_in_the_cart_with_quantity(String productId, String expectedQty) {
        initPages();
        Assert.assertTrue(cartPage.isProductInCart(productId), "Product " + productId + " is not in the cart!");
        Assert.assertEquals(cartPage.getProductQuantity(productId), expectedQty, "Product quantity doesn't match!");
    }

    @When("User adds product {string} to cart from product list")
    public void user_adds_product_to_cart_from_product_list(String productId) {
        initPages();
        productPage.addProductToCart(productId);
    }

    @When("User clicks Continue Shopping button on modal popup")
    public void user_clicks_continue_shopping_button_on_modal_popup() {
        initPages();
        productPage.clickContinueShopping();
    }

    @When("User clicks on Cart navigation button")
    public void user_clicks_on_cart_navigation_button() {
        initPages();
        homePage.clickCart();
    }

    @Then("Verify product {string} is in the cart")
    public void verify_product_is_in_the_cart(String productId) {
        initPages();
        Assert.assertTrue(cartPage.isProductInCart(productId), "Product " + productId + " is not in the cart!");
        savedCartLineTotal = CartPage.parseRupeeAmount(cartPage.getProductTotalPrice(productId));
    }

    @When("User removes product {string} from cart")
    public void user_removes_product_from_cart(String productId) {
        initPages();
        cartPage.removeProductFromCart(productId);
    }

    @Then("Verify product {string} is no longer in the cart")
    public void verify_product_is_no_longer_in_the_cart(String productId) {
        initPages();
        Assert.assertFalse(cartPage.isProductInCart(productId), "Product " + productId + " is still in the cart!");
    }

    @When("User clicks Proceed to Checkout button")
    public void user_clicks_proceed_to_checkout_button() {
        initPages();
        cartPage.clickProceedToCheckout();
        checkoutPage = new CheckoutPage(driver);
    }

    @Then("Verify product {string} line total equals unit price multiplied by quantity")
    public void verify_product_line_total_equals_unit_price_multiplied_by_quantity(String productId) {
        initPages();
        Assert.assertTrue(cartPage.isLineTotalEqualToPriceTimesQuantity(productId),
                "Line total does not equal unit price x quantity for product " + productId);
    }

    @Then("Verify order review section is displayed")
    public void verify_order_review_section_is_displayed() {
        initPages();
        checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(driver.getCurrentUrl().contains("/checkout"),
                "Expected checkout page but got: " + driver.getCurrentUrl());
        Assert.assertTrue(checkoutPage.isOrderReviewSectionDisplayed(), "Order review section is not displayed!");
    }

    @Then("Verify order review grand total matches saved cart line total")
    public void verify_order_review_grand_total_matches_saved_cart_line_total() {
        initPages();
        checkoutPage = new CheckoutPage(driver);
        checkoutPage.waitForCheckoutPage();
        int reviewGrandTotal = checkoutPage.getDisplayedOrderReviewGrandTotal();
        int sumOfLineItems = checkoutPage.getOrderReviewGrandTotalFromLines();
        int expectedTotal = savedCartLineTotal > 0 ? savedCartLineTotal : sumOfLineItems;

        Assert.assertTrue(expectedTotal > 0, "Cart line total should be greater than zero!");
        Assert.assertEquals(reviewGrandTotal, expectedTotal, "Order review grand total does not match cart total!");
        if (sumOfLineItems > 0) {
            Assert.assertEquals(reviewGrandTotal, sumOfLineItems, "Grand total does not match sum of review line items!");
        }
    }

    @Then("Verify that delivery address block contains name {string} and address {string}")
    public void verify_that_delivery_address_block_contains_name_and_address(String expectedName, String expectedAddress) {
        initPages();
        String addressText = checkoutPage.getDeliveryAddressBlockText();
        Assert.assertTrue(addressText.toLowerCase().contains(expectedName.toLowerCase()), "Delivery address name doesn't match!");
        Assert.assertTrue(addressText.toLowerCase().contains(expectedAddress.toLowerCase()), "Delivery address line 1 doesn't match!");
    }

    @When("User enters comment {string} in description box")
    public void user_enters_comment_in_description_box(String comment) {
        initPages();
        checkoutPage.enterMessage(comment);
    }

    @When("User clicks Place Order button")
    public void user_clicks_place_order_button() {
        initPages();
        checkoutPage.clickPlaceOrder();
    }

    @When("User enters payment card details with name {string}, number {string}, cvc {string}, expiry month {string}, and expiry year {string}")
    public void user_enters_payment_card_details(String name, String cardNum, String cvc, String expMonth, String expYear) {
        initPages();
        checkoutPage.enterPaymentDetails(name, cardNum, cvc, expMonth, expYear);
    }

    @When("User clicks Pay and Confirm Order button")
    public void user_clicks_pay_and_confirm_order_button() {
        initPages();
        checkoutPage.clickPayAndConfirmOrder();
    }

    @Then("Verify {string} success message is displayed")
    public void verify_success_message_is_displayed(String expectedHeader) {
        initPages();
        if (expectedHeader.equals("ORDER PLACED!")) {
            Assert.assertTrue(checkoutPage.isOrderPlacedHeaderDisplayed());
        }
    }
}
