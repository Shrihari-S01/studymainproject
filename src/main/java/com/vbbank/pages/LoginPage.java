package com.vbbank.pages;

import com.vbbank.core.SmartWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.vbbank.utils.Locators.testId;

public class LoginPage extends BasePage {

    private final By formLogin = testId("form-logi");
    private final By username = testId("input-username");
    private final By password = testId("input-password");
    private final By btnLogin = testId("btn-login");
    private final By btnQuickUser = testId("btn-quick-login-user");
    private final By btnQuickAdmin = testId("btn-quick-login-admin");
    private final By linkRegister = testId("link-register");

    public LoginPage(WebDriver driver, SmartWaits waits) {
        super(driver, waits);
    }

    public void waitForPage() {
        waits.visible(formLogin);
    }

    public boolean isAt() {
        return actions.present(formLogin);
    }

    public void openRegister() {
        actions.click(linkRegister);
    }

    public void quickUserLogin() {
        actions.click(btnQuickUser);
    }

    public void quickAdminLogin() {
        actions.click(btnQuickAdmin);
        waits.urlNotContains("/login");
    }

    public void login(String user, String pass) {
        actions.type(username, user);
        actions.type(password, pass);
        actions.click(btnLogin);
    }
}
