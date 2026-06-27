package stepDefinitions;

import org.openqa.selenium.By;
import org.testng.Assert;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utilities.DriverFactory;

public class LogoutSteps {

    LoginPage login;

    @Given("User is logged into application")
    public void user_is_logged_into_application() {

        DriverFactory.getDriver()
        .get("https://demowebshop.tricentis.com/");

        login = new LoginPage(
                DriverFactory.getDriver());

        login.login("your_email@gmail.com",
                    "Test@123");
    }

    @When("User clicks logout")
    public void user_clicks_logout() {

        login.logout();
    }

    @Then("User should be logged out successfully")
    public void user_should_be_logged_out_successfully() {

        boolean status =
        DriverFactory.getDriver()
        .findElement(By.linkText("Log in"))
        .isDisplayed();

        Assert.assertTrue(status);

        DriverFactory.getDriver().quit();
        
    }
}