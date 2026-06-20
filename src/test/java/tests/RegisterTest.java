package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.RegisterPage;

public class RegisterTest extends BaseTest {

    @Test
    public void registerTest() {

        RegisterPage register =
                new RegisterPage(driver);

        register.registerUser(
                "Sai Saran",
                "test@gmail.com",
                "123456");

        System.out.println("Registration Successful");
    }
}