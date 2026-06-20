package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.RegisterPage;

public class BookRideTest extends BaseTest {

    @Test
    public void bookRideTest() {

        RegisterPage register =
                new RegisterPage(driver);

        register.registerUser(
                "Sai Saran",
                "test@gmail.com",
                "123456");

        LoginPage login =
                new LoginPage(driver);

        login.login(
                "test@gmail.com",
                "123456");

        DashboardPage dashboard =
                new DashboardPage(driver);

        dashboard.bookRide(
                "Hyderabad",
                "Airport",
                "SUV");

        System.out.println("Ride Booked Successfully");
    }
}