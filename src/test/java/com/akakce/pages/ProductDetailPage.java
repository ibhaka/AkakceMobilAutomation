package com.akakce.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailPage {

    AndroidDriver driver;

    @AndroidFindBy(id = "com.akakce.akakce:id/detailBtnLayout")
    private WebElement goToProductButton;

    @AndroidFindBy(xpath = "//*[contains(@text,'Satıcıya Git')]")
    private WebElement goToSellerButton;

    public ProductDetailPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void clickGoToProduct() {
        goToProductButton.click();
    }

    public boolean isGoToSellerButtonDisplayed() {
        try {

            // Scroll
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true))" +
                            ".scrollIntoView(new UiSelector().textContains(\"Satıcıya Git\"));"));

            // Wait
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(goToSellerButton));

            return goToSellerButton.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }
}