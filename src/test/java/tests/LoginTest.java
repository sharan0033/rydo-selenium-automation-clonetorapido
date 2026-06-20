package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.RegisterPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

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

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
                pageSource.contains("Welcome Sai Saran"));

        System.out.println("Login Successful");
    }
}