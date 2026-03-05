package com.vbbank.pages;

import com.vbbank.core.SmartWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.vbbank.utils.Locators.testId;

public class TransferPage extends BasePage {

    private final By availableBalance = testId("available-balance");
    private final By recipient = testId("input-recipient-account");
    private final By amount = testId("input-amount");
    private final By description = testId("input-description");
    private final By submit = testId("btn-submit-transfer");

    private final By searchResult0 = testId("search-result-0");
    private final By alertSuccess = testId("alert-success");
    private final By alertError = testId("alert-error");

    public TransferPage(WebDriver driver, SmartWaits waits) {
        super(driver, waits);
    }

    public void waitForForm() {
        waits.visible(submit);
        waits.visible(availableBalance);
    }

    public boolean isAt() { return actions.present(submit); }

    public void setRecipient(String value) { actions.type(recipient, value); }
    public void selectFirstSuggestion() { waits.visible(searchResult0); actions.click(searchResult0); }
    public void setAmount(String value) { actions.type(amount, value); }
    public void setDescription(String value) { actions.type(description, value); }
    public void submit() { actions.click(submit); }

    public void waitSuccess() { waits.visible(alertSuccess); }
    public boolean hasSuccess() { return actions.present(alertSuccess); }
    public boolean hasError() { return actions.present(alertError); }
    public String recipientValue() { return waits.visible(recipient).getAttribute("value"); }
}
