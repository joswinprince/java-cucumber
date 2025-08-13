Feature: Login functionality

  Scenario: User logs in successfully
    Given user is on login page
    When user enters valid credentials
    Then user should see the homepage
