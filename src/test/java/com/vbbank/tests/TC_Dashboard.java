package com.vbbank.tests;

import com.vbbank.core.BaseTest;
import com.vbbank.core.Config;
import com.vbbank.pages.DashboardPage;
import com.vbbank.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_Dashboard extends BaseTest {

    @BeforeMethod
    public void prep() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();
        intent("Quick login user");
        login.quickUserLogin();

        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Open dashboard");
        dash.open();
    }

    @Test
    public void TC09_balance_and_account_visible() {
        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Dashboard should show balance and account number");
        dash.waitForLoaded();
        Assert.assertTrue(dash.accountText() != null && !dash.accountText().isEmpty());
    }

    @Test
    public void TC10_stats_cards_visible() {
        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Dashboard stats cards should be visible");
        Assert.assertTrue(dash.statsPresent());
    }

    @Test
    public void TC11_dashboard_reopen_is_stable() {
        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Reopen dashboard from nav");
        dash.open();
        Assert.assertTrue(dash.isAt());
    }

    @Test
    public void TC12_dashboard_logout_works() {
        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Logout should return to login");
        dash.logout();
        LoginPage login = new LoginPage(driver, waits);
        login.waitForPage();
        Assert.assertTrue(login.isAt());
    }
}
