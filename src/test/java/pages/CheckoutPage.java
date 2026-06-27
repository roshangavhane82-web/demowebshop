package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;
    WebDriverWait wait;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void checkout() {

        // Open Cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.className("cart-label")))
                .click();

        // Accept Terms
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("termsofservice")))
                .click();

        // Checkout
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("checkout")))
                .click();

        // Billing Address Continue
        
     // ADD BILLING DETAILS HERE
        Select country = new Select(
        driver.findElement(By.id("BillingNewAddress_CountryId")));
        country.selectByVisibleText("India");
        
        driver.findElement(By.id("BillingNewAddress_City"))
        .sendKeys("Pune");

        driver.findElement(By.id("BillingNewAddress_Address1"))
        .sendKeys("MG Road Pune");

        driver.findElement(By.id("BillingNewAddress_ZipPostalCode"))
        .sendKeys("411001");

        driver.findElement(By.id("BillingNewAddress_PhoneNumber"))
        .sendKeys("9876543210");

        
        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='Billing.save()']")))
                .click();

        // Shipping Address Continue
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='Shipping.save()']")))
         
                .click();

        // Shipping Method Continue
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='ShippingMethod.save()']")))
                .click();

        // Payment Method Continue
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='PaymentMethod.save()']")))
                .click();

        // Payment Information Continue
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='PaymentInfo.save()']")))
                .click();

        // Confirm Order
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@onclick='ConfirmOrder.save()']")))
                .click();
    }
}