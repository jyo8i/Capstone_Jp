Feature: Products Search and Category Filtering Module

  Background:
    Given User navigates to the home page
    And User clicks on Products button

  Scenario: Search products using keyword
    Then Verify user is on All Products page
    When User searches for product keyword "Blue"
    Then Verify "Searched Products" header is visible

  Scenario: Verify product details
    Then Verify user is on All Products page
    When User clicks on View Product for the first product
    Then Verify product details page is visible
    And Verify product name, category, price, availability, condition, and brand are displayed

  Scenario: Verify product category filtering
    When User clicks on Women category in the left sidebar
    And User clicks on Dress subcategory link
    Then Verify that the category page heading is "WOMEN - DRESS PRODUCTS"
