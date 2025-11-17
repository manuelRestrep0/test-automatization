package org.calidad.udea.config;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverSetup {

    static {
        WebDriverManager.firefoxdriver().setup();

        System.setProperty("wdm.auto", "false");

        System.setProperty("wdm.force", "false");

        System.clearProperty("webdriver.chrome.driver");
    }
}
