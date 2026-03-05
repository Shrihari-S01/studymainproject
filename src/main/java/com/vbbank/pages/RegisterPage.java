package com.vbbank.pages;

import com.vbbank.core.SmartWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.vbbank.utils.Locators.testId;

public class RegisterPage extends BasePage {

    private final By fullname = testId("input-fullname");
    private final By email = testId("input-email");
    private final By username = testId("input-username");
    private final By password = testId("input-password");
    private final By confirm = testId("input-confirm-password");
    private final By btnRegister = testId("btn-register");

    public RegisterPage(WebDriver driver, SmartWaits waits) {
        super(driver, waits);
    }

    public void waitForForm() {
        waits.visible(fullname);
    }

    public void register(String name, String mail, String user, String pass) {
        actions.type(fullname, name);
        actions.type(email, mail);
        actions.type(username, user);
        actions.type(password, pass);
        actions.type(confirm, pass);
        actions.click(btnRegister);
    }
}
