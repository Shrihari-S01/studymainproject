package com.vbbank.tests;

import com.vbbank.core.BaseTest;
import com.vbbank.core.Config;
import com.vbbank.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_Authentication extends BaseTest {

    @Test
    public void TC01_quick_user_login() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Click Quick Login (User) button");
        login.quickUserLogin();

        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Verify dashboard balance is visible");
        dash.waitForLoaded();
        Assert.assertTrue(dash.isAt());
    }

    @Test
    public void TC02_logout_returns_login() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Quick login as user");
        login.quickUserLogin();

        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Logout from dashboard");
        dash.logout();

        intent("Login form should appear after logout");
        login.waitForPage();
        Assert.assertTrue(login.isAt());
    }

    @Test
    public void TC03_login_form_visible() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        intent("Verify login form is visible");
        login.waitForPage();
        Assert.assertTrue(login.isAt());
    }

    @Test
    public void TC04_register_link_opens_register() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Open registration page");
        login.openRegister();

        RegisterPage reg = new RegisterPage(driver, waits);
        intent("Registration form should be visible");
        reg.waitForForm();
        Assert.assertTrue(true);
    }

    @Test
    public void TC05_unauth_admin_redirects_to_login() {
        intent("Unauthenticated admin access should redirect to login");
        driver.get(Config.baseUrl() + "admin");
        waits.urlContainsEither("/login", "/login");
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    public void TC06_unauth_admin_users_redirects_to_login() {
        intent("Unauthenticated admin/users access should redirect to login");
        driver.get(Config.baseUrl() + "admin/users");
        waits.urlContainsEither("/login", "/login");
        Assert.assertTrue(driver.getCurrentUrl().contains("/login"));
    }
}
