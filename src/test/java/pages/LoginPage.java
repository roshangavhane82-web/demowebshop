package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String email,String pwd) {

        driver.findElement(By.linkText("Log in")).click();

        driver.findElement(By.id("Email"))
        .sendKeys(email);

        driver.findElement(By.id("Password"))
        .sendKeys(pwd);

        driver.findElement(By.xpath("//input[@value='Log in']"))
        .click();
    }

	public void logout() {
		// TODO Auto-generated method stub
		
	}
}