package com.akakce.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;
import java.util.Map;

public class HomePage {

    AndroidDriver driver;

    @AndroidFindBy(id = "com.android.permissioncontroller:id/permission_allow_button")
    private WebElement allowNotificationButton;

    @AndroidFindBy(id = "com.akakce.akakce:id/close")
    private WebElement closeBannerButton;

    @AndroidFindBy(id = "com.akakce.akakce:id/searchTextView")
    private WebElement searchBox;

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void handleNotificationPermission() {
        try {
            if (allowNotificationButton.isDisplayed()) {
                allowNotificationButton.click();
            }
        } catch (Exception e) {
            // Notification permission not shown, continue
        }
    }

    public void closeBannerIfExists() {
        try {
            if (closeBannerButton.isDisplayed()) {
                closeBannerButton.click();
            }
        } catch (Exception e) {
            // Banner not found, continue
        }
    }

    public void searchForProduct(String productName) {
        searchBox.click();
        searchBox.sendKeys(productName);
        driver.executeScript("mobile: pressKey", Map.of("keycode", 66)); // 66 = ENTER key
    }
}