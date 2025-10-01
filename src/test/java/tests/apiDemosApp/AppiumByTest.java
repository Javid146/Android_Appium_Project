package tests.apiDemosApp;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import io.appium.java_client.AppiumDriver;
import pages.apiDemosAppPages.ViewsPage;

public class AppiumByTest extends Base {

    AppiumDriver driver;
    ViewsPage viewsPage;

    @BeforeMethod
    public void setup() {
        // System gets GeneralStoreApp key value from global.properties and uses in base.java Capabilites
        driver = Capabilities("apiDemoApp");
        viewsPage = new ViewsPage(driver);
    }

    @Test
    public void test() {

        /*
         * By = Selenium locators only (id, name, xpath, css, etc.).
         * AppiumBy = Adds Appium’s mobile-specific strategies (like accessibilityId,
         * androidUIAutomator, iOSClassChain)
         * 
         * Examples:
         * driver.findElement(AppiumBy.accessibilityId("Login"));
         * driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text('OK')")
         * );
         * driver.findElement(AppiumBy.iOSNsPredicateString("label == 'OK'"));
         */
        viewsPage.views.click();
        // FIND CLICKABLE ELEMENTS
        System.out.println("clickableElements.size: " + viewsPage.clickableElements.size());
    }
}
