package com.akakce.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.util.List;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

public class SearchResultPage {

    AndroidDriver driver;

    @AndroidFindBy(id = "com.akakce.akakce:id/filter")
    private WebElement filterButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='4K']")
    private WebElement filterOption4K;

    @AndroidFindBy(id = "com.akakce.akakce:id/apply")
    private WebElement showProductsButton;

    @AndroidFindBy(id = "com.akakce.akakce:id/close_icon")
    private WebElement closePopupButton;

    @AndroidFindBy(id = "com.akakce.akakce:id/sortText")
    private WebElement sortingButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='En Yüksek Fiyat']")
    private WebElement highestPriceOption;

    @AndroidFindBy(xpath = "(//androidx.recyclerview.widget.RecyclerView//android.widget.LinearLayout)")
    private List<WebElement> productList;

    public SearchResultPage(AndroidDriver driver) {
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    public void clickFilterButton() {
        // Scroll down multiple times to find filter button
        for (int i = 0; i < 3; i++) {
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1)
                    .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1500))
                    .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 500))
                    .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(List.of(swipe));

            try {
                if (filterButton.isDisplayed()) {
                    filterButton.click();
                    return;
                }
            } catch (Exception e) {
                // Filter button not visible yet, continue scrolling
            }
        }
        filterButton.click();
    }

    public void select4KAndShowProducts() {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1500))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), 540, 500))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(swipe));
        filterOption4K.click();

        // Click show products button using exact coordinates
        PointerInput finger2 = new PointerInput(PointerInput.Kind.TOUCH, "finger2");
        Sequence tap = new Sequence(finger2, 1)
                .addAction(finger2.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 800, 1960))
                .addAction(finger2.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger2.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(tap));
    }

    public void selectHighestPrice() {
        // Close popup if exists
        try {
            if (closePopupButton.isDisplayed()) {
                closePopupButton.click();
            }
        } catch (Exception e) {
            // Popup not found, continue
        }
        sortingButton.click();
        highestPriceOption.click();
    }

    public void clickOnProduct(int index) {
        // Scroll until we have enough products loaded
        for (int i = 0; i < 3; i++) {
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1)
                    .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), 540, 1500))
                    .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), 540, 800))
                    .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            driver.perform(List.of(swipe));
        }
        // Click the last visible product in the list
        int size = productList.size();
        productList.get(size - 2).click();
    }
}