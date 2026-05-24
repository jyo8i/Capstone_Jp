Feature: User Signup and Login Module

  Background:
    Given User navigates to the home page

  Scenario: Register user with valid details
    And User clicks on Signup / Login button
    When User enters name and a unique email address for signup
    And User clicks Signup button
    Then User should be redirected to the account creation form page
    When User fills the registration form details with "Mr.", "Password123!", "21", "May", "1995", "John", "Doe", "Acme Corp", "123 Main St", "United States", "New York", "New York City", "10001", "1234567890"
    And User clicks Create Account button
    Then Verify "ACCOUNT CREATED!" message is displayed
    And User clicks Continue button
    Then Verify user is logged in as the registered name
    When User clicks Logout button
    Then Verify user is redirected to the login page

  Scenario: Verify signup validation messages for empty fields
    And User clicks on Signup / Login button
    When User submits signup form with empty name and email
    Then Verify signup form validation is displayed for required fields

  Scenario: Verify login validation messages for empty fields
    And User clicks on Signup / Login button
    When User submits login form with empty email and password
    Then Verify login form validation is displayed for required fields

  Scenario: Verify account details validation for empty required fields
    And User clicks on Signup / Login button
    When User enters name and a unique email address for signup
    And User clicks Signup button
    And User clicks Create Account button without filling required fields
    Then Verify registration form validation is displayed for first name field

  Scenario: Register user with existing email
    Given User has registered a test account with password "Password123!"
    And User navigates to the home page
    And User clicks on Signup / Login button
    When User enters name "Capstone Tester" and the registered unique email for signup
    And User clicks Signup button
    Then Verify signup error message "Email Address already exist!" is displayed

  Scenario: Login with valid credentials
    Given User has registered a test account with password "Password123!"
    And User navigates to the home page
    And User clicks on Signup / Login button
    When User enters the registered unique email and password "Password123!" for login
    And User clicks Login button
    Then Verify user is logged in as the registered name

  Scenario: Login with invalid credentials
    And User clicks on Signup / Login button
    When User enters invalid email "invalid_user_capstone@gmail.com" and password "WrongPassword123!" for login
    And User clicks Login button
    Then Verify login error message "Your email or password is incorrect!" is displayed

  Scenario: Verify logout functionality
    Given User has registered a test account with password "Password123!"
    And User navigates to the home page
    And User clicks on Signup / Login button
    When User enters the registered unique email and password "Password123!" for login
    And User clicks Login button
    Then Verify user is logged in as the registered name
    When User clicks Logout button
    Then Verify user is redirected to the login page

  Scenario: Delete the registered user account
    Given User has registered a test account with password "Password123!"
    And User navigates to the home page
    And User clicks on Signup / Login button
    When User enters the registered unique email and password "Password123!" for login
    And User clicks Login button
    Then Verify user is logged in as the registered name
    When User clicks Delete Account button
    Then Verify "ACCOUNT DELETED!" message is displayed
    And User clicks Continue button
