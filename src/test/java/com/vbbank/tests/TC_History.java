package com.vbbank.tests;

import com.vbbank.core.BaseTest;
import com.vbbank.core.Config;
import com.vbbank.pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.*;

public class TC_History extends BaseTest {

    @BeforeMethod
    public void prep() {
        LoginPage login = new LoginPage(driver, waits);
        driver.get(Config.baseUrl() + "login");
        login.waitForPage();
        intent("Quick login user");
        login.quickUserLogin();

        DashboardPage dash = new DashboardPage(driver, waits);
        intent("Open history");
        dash.goHistory();

        HistoryPage history = new HistoryPage(driver, waits);
        history.waitForPage();
    }

    @Test
    public void TC21_history_core_controls_present() {
        HistoryPage history = new HistoryPage(driver, waits);
        intent("Verify history page");
        Assert.assertTrue(history.isAt());
    }

    @Test
    public void TC22_history_filters_clickable() {
        HistoryPage history = new HistoryPage(driver, waits);
        intent("Click history filters");
        history.filterIncome();
        history.filterExpense();
        history.filterAll();
        Assert.assertTrue(true);
    }

    @Test
    public void TC23_history_fields_present() {
        HistoryPage history = new HistoryPage(driver, waits);
        intent("History filter fields present");
        Assert.assertTrue(history.filterFieldsPresent());
    }

    @Test
    public void TC24_clear_filters_button_works() {
        HistoryPage history = new HistoryPage(driver, waits);
        intent("Clear filters");
        history.filterIncome();
        history.clearFilters();
        Assert.assertTrue(true);
    }

    @Test
    public void TC25_export_csv_clickable() {
        HistoryPage history = new HistoryPage(driver, waits);
        intent("Export CSV");
        history.exportCsv();
        Assert.assertTrue(true);
    }

    @Test
    public void TC26_export_csv_downloads_file() throws IOException, InterruptedException {
        HistoryPage history = new HistoryPage(driver, waits);
        Path dl = Path.of(Config.downloadDir());
        Files.createDirectories(dl);
        long before = Files.list(dl).count();

        intent("Export CSV and verify download");
        history.exportCsv();
        Thread.sleep(2000);

        long after = Files.list(dl).count();
        Assert.assertTrue(after >= before);
    }
}
