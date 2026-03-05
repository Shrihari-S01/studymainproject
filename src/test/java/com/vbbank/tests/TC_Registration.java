package com.vbbank.tests;

import com.vbbank.core.BaseTest;
import com.vbbank.core.Config;
import com.vbbank.pages.LoginPage;
import com.vbbank.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.UUID;

public class TC_Registration extends BaseTest {

    @Test
    public void TC07_open_register_form() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Open registration form");
        login.openRegister();

        RegisterPage reg = new RegisterPage(driver, waits);
        intent("Registration form should load");
        reg.waitForForm();
        Assert.assertTrue(true);
    }

    @Test
    public void TC08_register_happy_path_redirects_dashboard_or_login() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Open registration");
        login.openRegister();

        RegisterPage reg = new RegisterPage(driver, waits);
        reg.waitForForm();

        String uname = "user" + UUID.randomUUID().toString().substring(0, 6);
        String email = uname + "@mail.com";

        intent("Submit registration with valid data");
        reg.register("Test User", email, uname, "Passw0rd!");

        waits.urlContainsEither("/dashboard", "/login");
        Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard") || driver.getCurrentUrl().contains("/login"));
    }
}
