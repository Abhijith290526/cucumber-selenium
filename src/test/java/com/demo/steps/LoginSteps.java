package com.demo.steps;

import io.cucumber.docstring.DocString;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.Map;

import org.junit.jupiter.api.Assertions;

import com.demo.common.ConfigReader;
import com.demo.common.DriverFactory;
import com.demo.pages.LoginPage;
import com.fasterxml.jackson.databind.ObjectMapper;

public class LoginSteps {

    LoginPage loginPage;

    @Given("User navigates to SauceDemo login page")
    public void navigateToLoginPage() {

    	String url = ConfigReader.getApplicationUrl();

        DriverFactory.getDriver().get(url);
    	
        DriverFactory.getDriver().get(
            "https://www.saucedemo.com/"
        );

        loginPage = new LoginPage(
            DriverFactory.getDriver(),
            DriverFactory.getDriverWait()
        );
    }

    
    @When("User enters username {string}")
    public void enterUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("User enters password {string}")
    public void enterPassword(String password) {
        loginPage.enterPassword(password);
    }

    @When("User clicks on login button")
    public void clickLoginButton() {
        loginPage.clickLogin();
    }

    @Then("User should be redirected to inventory page")
    public void verifyInventoryPage() {

    	Assertions.assertTrue(
            loginPage.getCurrentUrl().contains("inventory.html")
        );
    }

    @Then("User should see {string} page title")
    public void verifyPageTitle(String expectedTitle) 
    {
    	Assertions.assertEquals(
            expectedTitle,
            loginPage.getPageTitle()
        );
    }
    
    @Then("User should see error message {string}")
    public void verifyErrorMessage(String expectedError)
    {
    	Assertions.assertEquals(expectedError, loginPage.getErrorMessage());
   }
    
    @Then("User enters invalid password {string}")
    public void invalidPassword(String inpassword)
    {
    	loginPage.enterPassword(inpassword);
    }
    
    @Then("User doesnot enter username {string}")
    public void emptyUsername(String username)
    {
    	loginPage.enterUsername("");
    }
    
    @When("User enters username {string} and password {string}")
    public void enterUsernameAndPassword(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }
    
    @Then("User should see {string}")
	public void user_should_see(String expectedResult) {
	    Assertions.assertEquals(
	        expectedResult,
	        loginPage.getPageTitle()
	    );
	}
	
	@Then("User should see login error {string}")
	public void user_should_see_login_error(String errorMessage) {
	    Assertions.assertEquals(
	        errorMessage,
	        loginPage.getErrorMessage()
	    );
	}
	
	@When("User enters login details")
	public void user_enters_login_details(DocString docString)
	        throws Exception {

	    ObjectMapper mapper = new ObjectMapper();

	    Map<String, String> credentials =
	        mapper.readValue(
	            docString.getContent(),
	            Map.class
	        );

	    loginPage.enterUsername(credentials.get("username"));
	    loginPage.enterPassword(credentials.get("password"));
	}
	
	
}
