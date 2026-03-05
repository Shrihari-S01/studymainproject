package com.vbbank.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Files;
import java.nio.file.Path;

public final class DriverFactory {
    private DriverFactory() {}

    public static WebDriver newChrome() throws Exception {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        if (Config.headless()) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1400,1000");
        options.addArguments("--disable-gpu");

        Path dl = Path.of(Config.downloadDir());
        Files.createDirectories(dl);
        options.setExperimentalOption("prefs", java.util.Map.of(
                "download.default_directory", dl.toAbsolutePath().toString(),
                "download.prompt_for_download", false,
                "safebrowsing.enabled", true
        ));

        return new ChromeDriver(options);
    }
}
