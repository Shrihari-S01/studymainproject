package com.vbbank.pages;

import com.vbbank.core.SmartWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.vbbank.utils.Locators.testId;

public class DashboardPage extends BasePage {

    private final By navDashboard = testId("nav-link-dashboard");
    private final By navTransfer = testId("nav-link-transfer");
    private final By navHistory = testId("nav-link-history");

    private final By btnLogout = testId("btn-logout");
    private final By balance = testId("balance-amount");
    private final By account = testId("account-number");

    private final By statDeposits = testId("stat-total-deposits");
    private final By statTransfersOut = testId("stat-total-transfers-out");
    private final By statTxns = testId("stat-total-transactions");

    public DashboardPage(WebDriver driver, SmartWaits waits) {
        super(driver, waits);
    }

    public void waitForLoaded() {
        waits.visible(balance);
    }

    public void open() {
        actions.click(navDashboard);
        waitForLoaded();
    }

    public void goTransfer() { actions.click(navTransfer); }
    public void goHistory() { actions.click(navHistory); }
    public void logout() { actions.click(btnLogout); }

    public boolean isAt() { return actions.present(balance); }
    public boolean statsPresent() { return actions.present(statDeposits) && actions.present(statTransfersOut) && actions.present(statTxns); }
    public String accountText() { return waits.visible(account).getText(); }
}
