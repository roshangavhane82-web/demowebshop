package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import pages.RegistrationPage;
import utilities.DriverFactory;

public class RegistrationSteps {

    RegistrationPage reg;

    @Given("User opens browser")
    public void openBrowser() {

        DriverFactory.getDriver();
    }

    @When("User navigates to registration page")
    public void navigate() {

        DriverFactory.getDriver().get("https://demowebshop.tricentis.com/");
    }

    @When("User enters registration details")
    public void details() {

        reg = new RegistrationPage(DriverFactory.getDriver());
        reg.registerUser();
    }

    @Then("Registration should be successful")
    public void verify() {

        System.out.println("Registration Passed");
        
        
       
        
        
        
    }
}