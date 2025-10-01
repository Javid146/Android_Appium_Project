package tests.paytmApp;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import pages.generalStorePages.PaytmPage;
import utils.ActionUtil;
import utils.WaitUtil;

public class PaytmTest extends Base {

    AppiumDriver driver;
    PaytmPage paytmPage;
    ActionUtil actionUtil;
    WaitUtil waitUtil;

    @BeforeMethod
    public void setup() {
        driver = Capabilities("paytmApp");
        actionUtil = new ActionUtil(driver);
        waitUtil = new WaitUtil(driver);
        paytmPage = new PaytmPage(driver);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void test() throws InterruptedException {
        waitUtil.waitForVisibility(AppiumBy.androidUIAutomator("new UiSelector().text(\"Allow\")"));
        paytmPage.allow.click();
    }
}
