package stepdefinitions;

import java.io.IOException;

import Pages.HomePage;
import Pages.storagesize;
import Pages.PriceFilter;
import Pages.ProductResult;
import Pages.FurnishingMenu;
import Pages.GiftCard;
import io.cucumber.java.en.*;

public class Steps {

    HomePage home;
    storagesize storage;
    PriceFilter price;
    ProductResult result;
    FurnishingMenu furnishing;
    GiftCard giftCard;

    @When("user searches for {string}")
    public void user_searches_for(String product) {
        home = new HomePage(Hooks.driver);
        home.searchProduct(product);
    }

    @And("user selects open storage type")
    public void user_selects_open_storage_type() {
        storage = new storagesize(Hooks.driver);
        storage.clickStorageTypeAndSelectOpenStorage();
    }

    @And("user applies price filter")
    public void user_applies_price_filter() throws InterruptedException {
        price = new PriceFilter(Hooks.driver);
        price.setFilterByPrice();
    }

    @And("user prints first three products")
    public void user_prints_first_three_products() {
        result = new ProductResult(Hooks.driver);
        result.printFirstThreeItems();
    }

    @And("user prints furnishing submenu options")
    public void user_prints_furnishing_submenu_options() throws InterruptedException {
        furnishing = new FurnishingMenu(Hooks.driver);
        furnishing.goToHomeHoverAndPrintFurnishingOptions();
    }

    @Then("user completes gift card flow with invalid email")
    public void user_completes_gift_card_flow_with_invalid_email() throws IOException {
        giftCard = new GiftCard(Hooks.driver);
        giftCard.completeGiftCardFlow();
    }
}