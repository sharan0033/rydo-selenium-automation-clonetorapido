package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    private WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    private By email = By.id("loginEmail");
    private By password = By.id("loginPassword");

    private By loginBtn =
            By.xpath("//button[contains(text(),'Login')]");

    public void login(String userEmail,
                      String userPassword) {

        driver.findElement(email)
                .sendKeys(userEmail);

        driver.findElement(password)
                .sendKeys(userPassword);

        driver.findElement(loginBtn)
                .click();
    }
}