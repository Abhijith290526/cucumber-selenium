Feature: SauceDemo Login Validation

  Background:
    Given User navigates to SauceDemo login page

  @Smoke @Login @Positive
  Scenario Outline: Login validation with different credentials

    When User enters username "<username>"
    And User enters password "<password>"
    And User clicks on login button
    Then User should see "<expectedResult>"

    Examples:
      | username                | password     | expectedResult                     |
      | standard_user           | secret_sauce | Products                            |
      | problem_user            | secret_sauce | Products                            |
      | performance_glitch_user | secret_sauce | Products                            |

  @Negative @Login
  Scenario Outline: Login validation with invalid credentials

    When User enters username "<username>"
    And User enters password "<password>"
    And User clicks on login button
    Then User should see login error "<errorMessage>"
	Examples:
      | username        | password      | Epic sadface: Username and password do not match any user in this service                                                            |
      | invalid_user    | secret_sauce  | Epic sadface: Username and password do not match any user in this service             |
      | standard_user   | wrong_password| Epic sadface: Password is required            |
      |                 | secret_sauce  | Username is required                                                    |
      | standard_user   |               | Password is required                                                    |
      
      