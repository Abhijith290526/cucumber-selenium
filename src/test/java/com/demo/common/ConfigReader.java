package com.demo.common;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {

        try {
            FileInputStream fis = new FileInputStream(
                "src/test/resources/config.properties"
            );

            properties.load(fis);
            fis.close();

        } catch (IOException e) {

            throw new RuntimeException(
                "Unable to load config.properties", e
            );
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getApplicationUrl() {
        return getProperty("app.url");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(
            getProperty("headless")
        );
    }

    public static int getExplicitWait() {
        return Integer.parseInt(
            getProperty("explicit.wait")
        );
    }

    public static int getBrowserWidth() {
        return Integer.parseInt(
            getProperty("browser.width")
        );
    }

    public static int getBrowserHeight() {
        return Integer.parseInt(
            getProperty("browser.height")
        );
    }
}