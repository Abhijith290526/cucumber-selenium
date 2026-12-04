Feature: Login using Data Table

  Scenario: Login with valid credentials using Data Table

  Background:
  	Given User navigates to SauceDemo login page

    When User enters the following login details
      | username      | password     |
      | standard_user | secret_sauce |

    And User clicks on login button

    Then User should be redirected to inventory page
    

  Scenario: Login with multiple users	
	  When User enters the following user credentials
	    | username                | password     |
	    | standard_user           | secret_sauce |
	    | problem_user            | secret_sauce |
	    | performance_glitch_user | secret_sauce |
	    
	  