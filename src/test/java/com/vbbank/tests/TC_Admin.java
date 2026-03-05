package com.vbbank.tests;

import com.vbbank.core.BaseTest;
import com.vbbank.core.Config;
import com.vbbank.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC_Admin extends BaseTest {

    @Test
    public void TC27_admin_quick_login_allows_access_admin_url() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Quick login as admin");
        login.quickAdminLogin();

        AdminPage admin = new AdminPage(driver, waits);
        intent("Open /admin");
        admin.openAdmin();
        Assert.assertTrue(!admin.isRedirectedToLogin());
    }

    @Test
    public void TC28_admin_quick_login_allows_access_admin_users_url() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();

        intent("Quick login as admin");
        login.quickAdminLogin();

        AdminPage admin = new AdminPage(driver, waits);
        intent("Open /admin/users");
        admin.openAdminUsers();
        Assert.assertTrue(!admin.isRedirectedToLogin());
    }
}
