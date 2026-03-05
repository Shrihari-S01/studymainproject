package com.vbbank.pages;

import com.vbbank.core.SmartWaits;
import com.vbbank.utils.Actions;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final SmartWaits waits;
    protected final Actions actions;

    protected BasePage(WebDriver driver, SmartWaits waits) {
        this.driver = driver;
        this.waits = waits;
        this.actions = new Actions(waits);
    }
}
