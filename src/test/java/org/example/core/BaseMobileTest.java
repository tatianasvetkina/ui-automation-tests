package org.example.core;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;

public class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException {

        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName("WikipediaTest");
        options.setUdid(
                System.getProperty("android.udid", "emulator-5554")
        );
        options.setAppPackage("org.wikipedia");
        options.setAppActivity(".main.MainActivity");
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:adbExecTimeout", 60000);
        options.setCapability("appium:uiautomator2ServerInstallTimeout", 120000);

        driver = new AndroidDriver(
                URI.create(System.getProperty(
                        "appium.url", "http://127.0.0.1:4723"
                )).toURL(),
                options
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
