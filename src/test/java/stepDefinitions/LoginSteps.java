package stepDefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginSteps {

    LoginPage login;

    @Given("User is on Login page")
    public void user_is_on_login_page() {

        DriverFactory.getDriver()
        .get("https://demowebshop.tricentis.com/");
    }

    @When("User enters valid credentials")
    public void user_enters_valid_credentials() {

        login = new LoginPage(DriverFactory.getDriver());

        login.login(
                "testuser@gmail.com",
                "Test@123");
    }

    @When("Clicks Login button")
    public void clicks_login_button() {

        System.out.println("Login Button Clicked");
    }

    @Then("User should login successfully")
    public void user_should_login_successfully() {

        System.out.println("Login Successful");
        
       
    }
}