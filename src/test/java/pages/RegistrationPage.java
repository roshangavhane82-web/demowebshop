package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegistrationPage {

    WebDriver driver;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    By registerLink = By.linkText("Register");
    By gender = By.id("gender-male");
    By firstName = By.id("FirstName");
    By lastName = By.id("LastName");
    By email = By.id("Email");
    By password = By.id("Password");
    By confirmPassword = By.id("ConfirmPassword");
    By registerBtn = By.id("register-button");

    // Continue button after successful registration
    By continueBtn = By.xpath("//input[@value='Continue']");

    public void registerUser() {

        driver.findElement(registerLink).click();

        driver.findElement(gender).click();
        driver.findElement(firstName).sendKeys("Roshan");
        driver.findElement(lastName).sendKeys("john");

        driver.findElement(email)
              .sendKeys("roshan" + System.currentTimeMillis() + "@gmail.com");

        driver.findElement(password).sendKeys("Test@123");
        driver.findElement(confirmPassword).sendKeys("Test@123");

        driver.findElement(registerBtn).click();

        // Click Continue after registration success
        driver.findElement(continueBtn).click();
    }
}