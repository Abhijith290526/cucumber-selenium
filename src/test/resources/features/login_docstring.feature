Feature: Login using Doc String

  Scenario: Login with valid credentials using JSON data

    Given User navigates to SauceDemo login page

    When User enters login details
      """
      {
        "username": "standard_user",
        "password": "secret_sauce"
      }
      """

    And User clicks on login button

    Then User should be redirected to inventory page