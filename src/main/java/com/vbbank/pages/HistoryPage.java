package com.vbbank.pages;

import com.vbbank.core.SmartWaits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static com.vbbank.utils.Locators.testId;

public class HistoryPage extends BasePage {

    private final By exportCsv = testId("btn-export-csv");
    private final By filterAll = testId("filter-btn-all");
    private final By filterIncome = testId("filter-btn-income");
    private final By filterExpense = testId("filter-btn-expense");

    private final By startDate = testId("input-start-date");
    private final By endDate = testId("input-end-date");
    private final By minAmount = testId("input-min-amount");
    private final By maxAmount = testId("input-max-amount");
    private final By clearFilters = testId("btn-clear-filters");

    public HistoryPage(WebDriver driver, SmartWaits waits) { super(driver, waits); }

    public void waitForPage() { waits.visible(exportCsv); }
    public boolean isAt() { return actions.present(exportCsv); }

    public void filterIncome() { actions.click(filterIncome); }
    public void filterExpense() { actions.click(filterExpense); }
    public void filterAll() { actions.click(filterAll); }

    public void clearFilters() { actions.click(clearFilters); }

    public boolean filterFieldsPresent() {
        return actions.present(startDate) && actions.present(endDate) && actions.present(minAmount) && actions.present(maxAmount);
    }

    public void exportCsv() { actions.click(exportCsv); }
}
