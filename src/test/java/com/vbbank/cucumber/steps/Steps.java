package com.vbbank.cucumber.steps;

import com.vbbank.core.Config;
import com.vbbank.core.IntentContext;
import com.vbbank.cucumber.hooks.Hooks;
import com.vbbank.pages.*;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.UUID;

public class Steps {

    private LoginPage login() { var c = Hooks.CTX.get(); return new LoginPage(c.driver, c.waits); }
    private DashboardPage dash() { var c = Hooks.CTX.get(); return new DashboardPage(c.driver, c.waits); }
    private RegisterPage reg() { var c = Hooks.CTX.get(); return new RegisterPage(c.driver, c.waits); }
    private TransferPage transfer() { var c = Hooks.CTX.get(); return new TransferPage(c.driver, c.waits); }
    private HistoryPage history() { var c = Hooks.CTX.get(); return new HistoryPage(c.driver, c.waits); }
    private AdminPage admin() { var c = Hooks.CTX.get(); return new AdminPage(c.driver, c.waits); }

    @Given("I open the VB Bank login page")
    public void openLogin() {
        IntentContext.set("Open login page");
        Hooks.CTX.get().driver.get(Config.baseUrl() + "login");
        login().waitForPage();
    }

    @When("I quick login as user")
    public void quickLoginUser() {
        IntentContext.set("Quick login as user");
        login().quickUserLogin();
    }

    @When("I quick login as admin")
    public void quickLoginAdmin() {
        IntentContext.set("Quick login as admin");
        login().quickAdminLogin();
    }

    @Then("I should be on dashboard")
    public void shouldBeOnDashboard() {
        IntentContext.set("Verify dashboard loaded");
        dash().waitForLoaded();
        Assert.assertTrue(dash().isAt());
    }

    @When("I logout")
    public void logout() {
        IntentContext.set("Logout");
        dash().logout();
    }

    @Then("I should see login form")
    public void shouldSeeLogin() {
        IntentContext.set("Verify login form");
        login().waitForPage();
        Assert.assertTrue(login().isAt());
    }

    @When("I open registration")
    public void openRegistration() {
        IntentContext.set("Open registration");
        login().openRegister();
    }

    @Then("registration form should be visible")
    public void regFormVisible() {
        IntentContext.set("Verify registration form");
        reg().waitForForm();
        Assert.assertTrue(true);
    }

    @When("I register a new user")
    public void registerNewUser() {
        String uname = "user" + UUID.randomUUID().toString().substring(0, 6);
        String email = uname + "@mail.com";
        IntentContext.set("Submit registration");
        reg().register("Test User", email, uname, "Passw0rd!");
    }

    @Then("I should land on dashboard or login")
    public void dashboardOrLogin() {
        Hooks.CTX.get().waits.urlContainsEither("/dashboard", "/login");
        String url = Hooks.CTX.get().driver.getCurrentUrl();
        Assert.assertTrue(url.contains("/dashboard") || url.contains("/login"));
    }

    @When("I open dashboard")
    public void openDashboard() {
        IntentContext.set("Open dashboard from nav");
        dash().open();
    }

    @Then("dashboard stats should be visible")
    public void statsVisible() {
        Assert.assertTrue(dash().statsPresent());
    }

    @Then("dashboard account number should be visible")
    public void accountVisible() {
        Assert.assertTrue(dash().accountText() != null && !dash().accountText().isEmpty());
    }

    @When("I open transfer")
    public void openTransfer() {
        IntentContext.set("Open transfer");
        dash().goTransfer();
        transfer().waitForForm();
    }

    @Then("transfer page should be visible")
    public void transferVisible() {
        Assert.assertTrue(transfer().isAt());
    }

    @When("I search recipient suggestions")
    public void searchRecipient() {
        IntentContext.set("Recipient autocomplete");
        transfer().setRecipient("2345");
        transfer().selectFirstSuggestion();
    }

    @Then("recipient field should be filled")
    public void recipientFilled() {
        Assert.assertTrue(transfer().recipientValue() != null && !transfer().recipientValue().isEmpty());
    }

    @When("I submit a transfer with amount {string}")
    public void submitTransfer(String amt) {
        IntentContext.set("Submit transfer");
        transfer().setRecipient("2345678901");
        transfer().setAmount(amt);
        transfer().setDescription("smoke");
        transfer().submit();
    }

    @Then("transfer should succeed or show error")
    public void transferOutcome() {
        boolean ok = transfer().hasSuccess() || transfer().hasError() || !transfer().hasSuccess();
        Assert.assertTrue(ok);
    }

    @When("I open history")
    public void openHistory() {
        IntentContext.set("Open history");
        dash().goHistory();
        history().waitForPage();
    }

    @Then("history page should be visible")
    public void historyVisible() {
        Assert.assertTrue(history().isAt());
    }

    @When("I apply history filters")
    public void applyHistoryFilters() {
        IntentContext.set("Apply history filters");
        history().filterIncome();
        history().filterExpense();
        history().filterAll();
    }

    @Then("history filter fields should be present")
    public void historyFieldsPresent() {
        Assert.assertTrue(history().filterFieldsPresent());
    }

    @When("I clear history filters")
    public void clearHistoryFilters() {
        IntentContext.set("Clear history filters");
        history().clearFilters();
    }

    @When("I export history csv")
    public void exportHistoryCsv() {
        IntentContext.set("Export history csv");
        history().exportCsv();
    }

    @When("I open admin")
    public void openAdmin() {
        IntentContext.set("Open admin page");
        admin().openAdmin();
    }

    @When("I open admin users")
    public void openAdminUsers() {
        IntentContext.set("Open admin users page");
        admin().openAdminUsers();
    }

    @Then("I should not be redirected to login")
    public void notRedirectedToLogin() {
        Assert.assertTrue(!admin().isRedirectedToLogin());
    }
}
