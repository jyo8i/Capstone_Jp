Feature: Cart and Checkout Module

  Scenario: Add product and update quantity from details page
    Given User navigates to the home page
    And User clicks on Products button
    When User clicks on View Product for the first product
    And User updates quantity to "4" on product details page
    And User clicks Add to Cart button on product details page
    And User clicks View Cart link on modal popup
    Then Verify user is on the cart page
    And Verify product "1" is in the cart with quantity "4"

  Scenario: Remove product from cart
    Given User navigates to the home page
    And User clicks on Products button
    When User adds product "1" to cart from product list
    And User clicks Continue Shopping button on modal popup
    And User clicks on Cart navigation button
    Then Verify user is on the cart page
    And Verify product "1" is in the cart
    When User removes product "1" from cart
    Then Verify product "1" is no longer in the cart

  Scenario: Proceed to checkout and place order successfully
    Given User navigates to the home page
    And User clicks on Signup / Login button
    When User enters name "Capstone Tester" and a unique email address for signup
    And User clicks Signup button
    And User fills the registration form details with "Mr.", "Password123!", "21", "May", "1995", "Capstone Tester", "Doe", "Acme Corp", "123 Main St", "United States", "New York", "New York City", "10001", "1234567890"
    And User clicks Create Account button
    And User clicks Continue button
    Then Verify user is logged in as the registered name
    And User ensures logged in session before checkout
    When User clicks on Products button
    And User adds product "1" to cart from product list
    And User clicks View Cart link on modal popup
    Then Verify user is on the cart page
    And Verify product "1" is in the cart
    When User clicks Proceed to Checkout button
    Then Verify order review section is displayed
    And Verify order review grand total matches saved cart line total
    And Verify that delivery address block contains name "Capstone Tester" and address "123 Main St"
    When User enters comment "Please deliver between 9 AM and 5 PM" in description box
    And User clicks Place Order button
    And User enters payment card details with name "John Doe", number "4111111111111111", cvc "123", expiry month "12", and expiry year "2030"
    And User clicks Pay and Confirm Order button
    Then Verify "ORDER PLACED!" success message is displayed
    When User clicks Delete Account button
    Then Verify "ACCOUNT DELETED!" message is displayed
    And User clicks Continue button
