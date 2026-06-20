package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage {

    private WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    private By name = By.id("regName");
    private By email = By.id("regEmail");
    private By password = By.id("regPassword");

    private By registerBtn =
            By.xpath("//button[contains(text(),'Register')]");

    public void registerUser(String userName,
                             String userEmail,
                             String userPassword) {

        driver.findElement(name).sendKeys(userName);

        driver.findElement(email).sendKeys(userEmail);

        driver.findElement(password).sendKeys(userPassword);

        driver.findElement(registerBtn).click();
    }
}