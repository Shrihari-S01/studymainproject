package com.vbbank.core;

import driver.SelfHealingDriver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {

    protected WebDriver driver;
    protected SelfHealingDriver healingDriver;
    protected SmartWaits waits;

    protected void intent(String text) {
        IntentContext.set(text);
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        driver = DriverFactory.newChrome();
        healingDriver = new SelfHealingDriver(driver);
        waits = new SmartWaits(driver, healingDriver);
        driver.get(Config.baseUrl());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            if (driver != null) driver.quit();
        } finally {
            IntentContext.clear();
        }
    }
}
