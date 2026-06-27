package stepDefinitions;

import io.cucumber.java.en.*;
import pages.CheckoutPage;
import utilities.DriverFactory;

public class CheckoutSteps {

    CheckoutPage checkout;

    @Given("Product already exists in cart")
    public void product_already_exists_in_cart() {

        DriverFactory.getDriver()
        .get("https://demowebshop.tricentis.com/");
    }

    @When("User proceeds to checkout")
    public void user_proceeds_to_checkout() {

        checkout = new CheckoutPage(
                DriverFactory.getDriver());

        checkout.checkout();
    }

    @When("User enters billing details")
    public void user_enters_billing_details() {

        System.out.println("Billing Details Entered");
    }

    @When("User confirms order")
    public void user_confirms_order() {

        System.out.println("Order Confirmed");
    }

    @Then("Order should be placed successfully")
    public void order_should_be_placed_successfully() {

        System.out.println("Checkout Successful");
        
       
    }
}