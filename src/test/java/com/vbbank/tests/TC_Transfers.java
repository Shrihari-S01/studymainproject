package com.vbbank.tests;

import com.vbbank.core.BaseTest;
import com.vbbank.core.Config;
import com.vbbank.pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_Transfers extends BaseTest {

    @BeforeMethod
    public void prep() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();
        intent("Quick login user");
        login.quickUserLogin();

        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Go to transfer");
        dash.goTransfer();

        TransferPage transfer = new TransferPage(driver, waits);
        transfer.waitForForm();
    }

    @Test
    public void TC13_transfer_page_elements_present() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Verify transfer page visible");
        Assert.assertTrue(transfer.isAt());
    }

    @Test
    public void TC14_autocomplete_sets_value() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Recipient autocomplete should fill value");
        transfer.setRecipient("2345");
        transfer.selectFirstSuggestion();
        Assert.assertTrue(transfer.recipientValue() != null && !transfer.recipientValue().isEmpty());
    }

    @Test
    public void TC15_successful_transfer_small_amount() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Submit small transfer");
        transfer.setRecipient("2345678901");
        transfer.setAmount("1");
        transfer.setDescription("smoke");
        transfer.submit();
        transfer.waitSuccess();
        Assert.assertTrue(transfer.hasSuccess());
    }

    @Test
    public void TC16_xss_description_does_not_break() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Transfer with XSS-like description should still succeed");
        transfer.setRecipient("2345678901");
        transfer.setAmount("2");
        transfer.setDescription("<script>alert(1)</script>");
        transfer.submit();
        transfer.waitSuccess();
        Assert.assertTrue(transfer.hasSuccess());
    }

    @Test
    public void TC17_invalid_amount_blocks_or_errors() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Invalid amount should error");
        transfer.setRecipient("2345678901");
        transfer.setAmount("0");
        transfer.submit();
        Assert.assertTrue(transfer.hasError() || !transfer.hasSuccess());
    }

    @Test
    public void TC18_excessive_amount_blocks_or_errors() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Excessive amount should error");
        transfer.setRecipient("2345678901");
        transfer.setAmount("9999999");
        transfer.submit();
        Assert.assertTrue(transfer.hasError() || !transfer.hasSuccess());
    }

    @Test
    public void TC19_required_fields_enforced() {
        TransferPage transfer = new TransferPage(driver, waits);
        intent("Missing fields should error");
        transfer.setRecipient("");
        transfer.setAmount("");
        transfer.submit();
        Assert.assertTrue(transfer.hasError() || !transfer.hasSuccess());
    }

    @Test
    public void TC20_transfer_then_go_history() {
        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Navigate to history");
        dash.goHistory();
        HistoryPage history = new HistoryPage(driver, waits);
        history.waitForPage();
        Assert.assertTrue(history.isAt());
    }
}
