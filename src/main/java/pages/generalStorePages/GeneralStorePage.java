package pages.generalStorePages;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.remote.SupportsContextSwitching;
import utils.ActionUtil;
import utils.WaitUtil;

public class GeneralStorePage {

    AppiumDriver driver;
    WaitUtil waitUtil;
    ActionUtil actionUtil;

    public GeneralStorePage(AppiumDriver driver) {
        this.driver = driver;
        waitUtil = new WaitUtil(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        actionUtil = new ActionUtil(this.driver);
    }

    By nameInputLocator = AppiumBy.id("com.androidsample.generalstore:id/nameField");
    By productLocator = By.id("com.androidsample.generalstore:id/productName");
    By viewsLocator = AppiumBy.androidUIAutomator("new UiSelector().text(\"Views\")");
    By promoCheckboxLocator = AppiumBy.xpath(
            "//android.widget.CheckBox[@text=\"Send me e-mails on discounts related to selected products in future\"]");
    By termsConditionsLocator = AppiumBy
            .xpath("//android.widget.TextView[@resource-id=\"com.androidsample.generalstore:id/termsButton\"]");

    @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    public WebElement nameInput;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnProceed")
    public WebElement completePurchase;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    public WebElement letsShopBtn;

    public void selecCountry(String countryName) {
        By country = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\""
                        + countryName
                        + "\"))");
        driver.findElement(country).click();
    }

    public void verifyToastText() {

        WebElement toastElement = waitUtil.waitForPresence(AppiumBy.xpath("//android.widget.Toast[1]"));
        String toastMessage = toastElement.getAttribute("text");
        System.out.println("Toast message: " + toastMessage);
        Assert.assertEquals(toastMessage, "Please enter your name");
    }

    public boolean productsAreVisible() {
        WebElement products = waitUtil
                .waitForVisibility(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title"));
        return products.isDisplayed();
    }

    public void clickSpinnerCountryMethod() {
        waitUtil.waitForVisibility(nameInputLocator);
        By spinnerLocator = AppiumBy.id("com.androidsample.generalstore:id/spinnerCountry");
        WebElement spinnerCountry = waitUtil.waitForVisibility(driver.findElement(spinnerLocator));
        spinnerCountry.click();
    }

    public void login(String countryName) {
        waitUtil.waitForVisibility(nameInputLocator);
        nameInput.sendKeys("cucu");
        nameInput.click();
        clickSpinnerCountryMethod();

        By country = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\""
                        + countryName + "\"))");
        driver.findElement(country).click();

        // Login
        letsShopBtn.click();
    }

    public void scrollToSearchedProduct(String searchedProduct) {

        waitUtil.waitForPresence(AppiumBy.id("com.androidsample.generalstore:id/rvProductList"));
        /*
         * Scrolls the product list inside the RecyclerView/ListView with resource ID
         * "rvProductList"
         * Appium targets the parent list and scrolls until the desired product
         * element
         * is visible
         * textMatches(\"Jordan 6 Rings\").instance(0)) selects first matching element
         */
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().resourceId(\"com.androidsample.generalstore:id/rvProductList\"))"
                        + ".scrollIntoView(new UiSelector().textMatches(\"" + searchedProduct + "\").instance(0))"));
    }

    public void clickedSearchedProduct(String searchedProduct) {

        scrollToSearchedProduct(searchedProduct);

        // get list count of existing products
        waitUtil.waitForClickable(productLocator);
        List<WebElement> products = driver.findElements(productLocator);

        // Click searched product if name matches
        for (int i = 0; i < products.size(); i++) {
            String name = products.get(i).getText();

            if (name.equalsIgnoreCase(searchedProduct)) {
                driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
            }
        }
    }

    public void addToCart(String[] products) {

        for (String prdct : products) {
            scrollToSearchedProduct(prdct);

            List<WebElement> productsElements = driver
                    .findElements(productLocator);

            // Add product to cart if name matches
            for (int i = 0; i < productsElements.size(); i++) {
                String name = productsElements.get(i).getText();

                if (name.equalsIgnoreCase(prdct)) {
                    driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
                }
            }
        }
    }

    public void goToCart() {
        WebElement cart = waitUtil.waitForVisibility(
                driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")));
        cart.click();
    }

    public boolean totalSumOfProductsMatch(String[] products) {

        Double sumOfProduts = 0.0;
        for (int i = 0; i < products.length; i++) {

            // wait for visibility on new page
            waitUtil.waitForVisibility(By.xpath(
                    "//android.view.ViewGroup[@resource-id=\"com.androidsample.generalstore:id/toolbar\"]/android.widget.RelativeLayout"));

            // get product prices
            List<WebElement> priceElements = driver
                    .findElements(AppiumBy.id("com.androidsample.generalstore:id/productPrice"));

            String productPriceString = priceElements.get(i).getText().substring(1).trim();
            sumOfProduts += Double.parseDouble(productPriceString);
        }
        System.out.println("sumOfProduts: " + sumOfProduts);

        WebElement totalAmountElement = driver
                .findElement(AppiumBy.id("com.androidsample.generalstore:id/totalAmountLbl"));
        String totalAmountString = totalAmountElement.getText().substring(1).trim();
        Double totalAmountNum = Double.parseDouble(totalAmountString);
        System.out.println("totalAmountNum: " + totalAmountNum);

        return Math.abs(totalAmountNum - sumOfProduts) < 0.01;
    }

    /*
     * Switches the driver context between NATIVE_APP and WEBVIEW based on the given
     * substring.
     * Useful for hybrid apps where context switching is required (e.g., to interact
     * with web content).
     */
    public void switchContext(String contextSubstring) throws InterruptedException {

        Thread.sleep(2000);
        Set<String> contexts = ((SupportsContextSwitching) driver).getContextHandles();

        System.out.println("Available contexts:");
        for (String contextName : contexts) {
            System.out.println(" - " + contextName);
            if (contextName.contains(contextSubstring)) {
                System.out.println("Switching to context: " + contextName);
                ((SupportsContextSwitching) driver).context(contextName);
                return;
            }
        }
        System.out.println("⚠️ No context found containing: " + contextSubstring);
    }

    public void completePurchase() {

        WebElement promoCheckbox = waitUtil.waitForVisibility(driver.findElement(promoCheckboxLocator));
        actionUtil.tap(promoCheckbox);

        WebElement termsConditions = driver.findElement(termsConditionsLocator);
        actionUtil.longPress(termsConditions, Duration.ofSeconds(2));

        waitUtil.waitForClickable(driver.findElement(By.id("android:id/button1"))).click();
        completePurchase.click();
    }

    /*
     * WebView/Chrome tests: Appium will pick the Chromedriver provided in
     * Capabilities of baseTest.
     * So if chrome capabilites is not included in basetests, test will fail as
     * soon as it changes context to browser.
     *
     * Context shows you are on native app or on browser. Above for-each loop
     * prints contexts:
     * NATIVE_APP -> any app downloaded on Android
     * WEBVIEW_com.androidsample.generalstore -> shows browser
     */
    public void searchOnChrome() {
        waitUtil.waitForVisibility(By.cssSelector("[name='q']"));
        driver.findElement(By.cssSelector("[name='q']")).sendKeys("cucu");
        driver.findElement(By.cssSelector("[name='q']")).sendKeys(Keys.ENTER);

        // returns back to previous page. It is same as Back button on Android
        actionUtil.pressBack();
    }
}
