package com.demo.common;


import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DriverFactory {

    private static WebDriver driver;
    private static WebDriverWait wait;

    public static void initializeDriver() {
    	String browser = ConfigReader.getBrowser();

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();

            if (ConfigReader.isHeadless()) {
                options.addArguments("--headless=new");
            }

            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");

            options.addArguments(
                "--window-size=" +
                ConfigReader.getBrowserWidth() + "," +
                ConfigReader.getBrowserHeight()
            );

            driver = new ChromeDriver(options);

        } else {

            throw new RuntimeException(
                "Unsupported browser: " + browser
            );
        }
        
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.manage().window().maximize();
    }

    public static WebDriver getDriver() {
        return driver;
    }
    
    public static WebDriverWait getDriverWait() {
        return wait;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
