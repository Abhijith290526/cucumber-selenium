Feature: Login
  As a registered customer
  I want to log in
  So that I can access my account

  Background:
    Given User navigates to SauceDemo login page

  @Sanity @Positive 
  Scenario: Login with valid credentials
    When User enters username "standard_user"
    And User enters password "secret_sauce"
    And User clicks on login button
    Then User should be redirected to inventory page
    And User should see "Products" page title
    
    @Negative
    Scenario: Login with invalid username 
    When User enters username "wrong_user"
    And User enters password "secret_sauce"
    And User clicks on login button
    Then User should see error message "Epic sadface: Username and password do not match any user in this service"
    
    @Negative
    Scenario: Login with invalid username 
    When User enters username "wrong_user1"
    And User enters password "secret_sauce1"
    And User clicks on login button
    Then User should see error message "Epic sadface: Username and password do not match any user in this service"
    
    @Negative
    Scenario: Login with invalid password
    When User enters username "standard_user"
    And User enters invalid password "wrong_password" 
    And User clicks on login button
    Then User should see error message "Epic sadface: Username and password do not match any user in this service"
    
    @Negative 
    
    Scenario: Login with empty username 
    When User enters username ""
    And User enters password "secret_sauce"
    And User clicks on login button
    Then User should see error message "Epic sadface: Username is required"
    
    @Negative
    Scenario: Login with empty password 
    When User enters username "standard_user"
    And User enters password ""
    And User clicks on login button
    Then User should see error message "Epic sadface: Password is required"
    
    @Negative
    Scenario: Login with both empty fields 
    When User enters username ""
    And User enters password ""
    And User clicks on login button
    Then User should see error message "Epic sadface: Username is required"    
    
    @Positive 
  Scenario: Login with valid credentials
    When User enters username "standard_user" and password "secret_sauce"
    And User clicks on login button
    Then User should be redirected to inventory page
    And User should see "Products" page title
    
    