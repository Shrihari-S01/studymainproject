package com.vbbank.pages;

import com.vbbank.core.Config;
import com.vbbank.core.SmartWaits;
import org.openqa.selenium.WebDriver;

public class AdminPage extends BasePage {

    public AdminPage(WebDriver driver, SmartWaits waits) { super(driver, waits); }

    public void openAdmin() {
        driver.get(Config.baseUrl() + "admin");
        waits.urlContainsEither("/admin", "/login");
    }

    public void openAdminUsers() {
        driver.get(Config.baseUrl() + "admin/users");
        waits.urlContainsEither("/admin/users", "/login");
    }

    public boolean isRedirectedToLogin() {
        return driver.getCurrentUrl().contains("/login");
    }
}
