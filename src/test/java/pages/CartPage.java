package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addBookToCart() {

        driver.findElement(By.linkText("Books")).click();

        driver.findElement(
        By.xpath("(//input[@value='Add to cart'])[1]"))
        .click();
    }
}