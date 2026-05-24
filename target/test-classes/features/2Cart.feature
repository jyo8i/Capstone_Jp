Feature: Cart Module

  Scenario: Verify cart total amount matches price multiplied by quantity
    Given User navigates to the home page
    And User clicks on Products button
    When User clicks on View Product for the first product
    And User updates quantity to "3" on product details page
    And User clicks Add to Cart button on product details page
    And User clicks View Cart link on modal popup
    Then Verify user is on the cart page
    And Verify product "1" is in the cart with quantity "3"
    And Verify product "1" line total equals unit price multiplied by quantity
