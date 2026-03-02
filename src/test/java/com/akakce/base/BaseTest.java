package com.akakce.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {

    public static AndroidDriver driver;

    public static void initDriver() throws MalformedURLException {
        // Launch the application using monkey command
        try {
            Runtime.getRuntime().exec("adb shell monkey -p com.akakce.akakce -c android.intent.category.LAUNCHER 1");
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAppPackage("com.akakce.akakce");
        options.setAppActivity("com.akakce.akakce.ui.main.mainactivity.MainActivity");
        options.noReset();
        options.setCapability("appium:skipDeviceInitialization", true);
        options.setCapability("appium:dontStopAppOnReset", true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}