Feature: Contact Us Form Submission

  Scenario: Submit contact form with valid data and file upload
    Given User navigates to the home page
    And User clicks on Contact us button
    When User fills the contact form with name "John Doe", email "john@test.com", subject "Testing Support", and message "This is a capstone automation test message."
    And User uploads a sample test file
    And User clicks Contact Us Submit button
    And User accepts the confirmation browser popup alert
    Then Verify contact form success message "Success! Your details have been submitted successfully." is displayed
