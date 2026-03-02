package com.akakce.stepdefinitions;

import com.akakce.base.BaseTest;
import com.akakce.pages.HomePage;
import com.akakce.pages.ProductDetailPage;
import com.akakce.pages.SearchResultPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class AkakceSteps {

    HomePage homePage = new HomePage(BaseTest.driver);
    SearchResultPage searchResultPage = new SearchResultPage(BaseTest.driver);
    ProductDetailPage productDetailPage = new ProductDetailPage(BaseTest.driver);

    @Given("User opens the Akakce application")
    public void userOpensAkakceApplication() {
        homePage.handleNotificationPermission();
        homePage.closeBannerIfExists();
    }

    @When("User selects continue without membership option")
    public void userSelectsContinueWithoutMembership() {

    }

    @And("User types {string} in the search box and searches")
    public void userTypesInSearchBox(String productName) {
        homePage.searchForProduct(productName);
    }

    @And("User clicks the Filter button")
    public void userClicksFilterButton() {
        searchResultPage.clickFilterButton();
    }

    @And("User selects {string} option and clicks Show Products button")
    public void userSelects4KAndShowProducts(String option) {
        searchResultPage.select4KAndShowProducts();
    }

    @And("User selects Highest Price from sorting options")
    public void userSelectsHighestPrice() {
        searchResultPage.selectHighestPrice();
    }

    @And("User clicks on the 10th product and clicks Go to Product button")
    public void userClicksOn10thProduct() {
        searchResultPage.clickOnProduct(10);
        productDetailPage.clickGoToProduct();
    }

    @Then("User verifies that Go to Seller button is displayed on product detail screen")
    public void userVerifiesGoToSellerButton() {
        Assert.assertTrue(productDetailPage.isGoToSellerButtonDisplayed(),
                "Go to Seller button is not displayed!");
    }
}