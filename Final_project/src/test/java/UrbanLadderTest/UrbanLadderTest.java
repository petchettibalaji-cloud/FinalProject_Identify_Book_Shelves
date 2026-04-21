package UrbanLadderTest;
import java.io.IOException;

import org.testng.annotations.Test;

import Pages.FurnishingMenu;
import Pages.GiftCard;
import Pages.HomePage;
import Pages.PriceFilter;
import Pages.ProductResult;
import Pages.storagesize;
import core.BaseTest;

public class UrbanLadderTest extends BaseTest {

    @Test
    public void urbanLadderEndToEndTest() throws InterruptedException, IOException {

        HomePage home = new HomePage(driver);
        storagesize storage = new storagesize(driver);
        PriceFilter price = new PriceFilter(driver);
        ProductResult result = new ProductResult(driver);
        FurnishingMenu furnishing = new FurnishingMenu(driver);
        GiftCard giftCard = new GiftCard(driver);
        home.searchProduct("Bookshelf");

        storage.clickStorageTypeAndSelectOpenStorage();

        price.setFilterByPrice();

        result.printFirstThreeItems();

        furnishing.goToHomeHoverAndPrintFurnishingOptions();
        
        giftCard.completeGiftCardFlow();
    }
}