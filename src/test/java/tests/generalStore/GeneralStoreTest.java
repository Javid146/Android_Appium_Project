package tests.generalStore;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import io.appium.java_client.AppiumDriver;
import pages.generalStorePages.GeneralStorePage;
import utils.ActionUtil;

public class GeneralStoreTest extends Base {

    AppiumDriver driver;
    GeneralStorePage generalStorePage;
    ActionUtil actionUtil;

    @BeforeMethod
    public void setup() {
        driver = Capabilities("generalStoreApp");
        actionUtil = new ActionUtil(driver);
        generalStorePage = new GeneralStorePage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void toastTest() {
        generalStorePage.clickSpinnerCountryMethod();
        generalStorePage.selecCountry("Azerbaijan");
        generalStorePage.letsShopBtn.click();
        generalStorePage.verifyToastText();
    }

    @Test
    public void loginTest() {
        generalStorePage.login("Argentina");
        Assert.assertTrue(generalStorePage.productsAreVisible());
    }

    @Test
    public void addToCart() {

        generalStorePage.login("Brazil");

        String searchedProduct = "Jordan 6 Rings";
        generalStorePage.clickedSearchedProduct(searchedProduct);
    }

    @Test
    public void calculateSumOfTotalProductPrice() throws InterruptedException {

        generalStorePage.login("Brazil");
        String products[] = { "Air Jordan 4 Retro", "Air Jordan 1 Mid SE" };

        generalStorePage.addToCart(products);
        generalStorePage.goToCart();
        Assert.assertTrue(generalStorePage.totalSumOfProductsMatch(products));

        generalStorePage.completePurchase();
        generalStorePage.switchContext("WEBVIEW");

        generalStorePage.searchOnChrome();
    }
}