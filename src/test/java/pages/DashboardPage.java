package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DashboardPage {

    private WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    private By pickup = By.id("pickup");
    private By destination = By.id("destination");
    private By rideType = By.id("rideType");

    private By bookRideBtn =
            By.xpath("//button[contains(text(),'Book Ride')]");

    public void bookRide(String from,
                         String to,
                         String type) {

        driver.findElement(pickup).sendKeys(from);

        driver.findElement(destination).sendKeys(to);

        Select select =
                new Select(driver.findElement(rideType));

        select.selectByVisibleText(type);

        driver.findElement(bookRideBtn).click();
    }
}