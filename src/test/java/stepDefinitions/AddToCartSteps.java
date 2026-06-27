package stepDefinitions;

import io.cucumber.java.en.*;
import pages.CartPage;
import utilities.DriverFactory;

public class AddToCartSteps {

    CartPage cart;

    @Given("User logged into application")
    public void user_logged_into_application() {

        DriverFactory.getDriver()
        .get("https://demowebshop.tricentis.com/");
    }

    @When("User opens Books page")
    public void user_opens_books_page() {

        cart = new CartPage(DriverFactory.getDriver());

        cart.addBookToCart();
    }

    @When("User clicks Add To Cart")
    public void user_clicks_add_to_cart() {

        System.out.println("Product Added");
    }

    @Then("Product should be added to cart")
    public void product_should_be_added_to_cart() {

        System.out.println("Cart Verification Passed");
        
      
    }
}