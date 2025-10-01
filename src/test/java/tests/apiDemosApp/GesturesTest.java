package tests.apiDemosApp;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import pages.apiDemosAppPages.BasicsPage;
import pages.apiDemosAppPages.GesturesPage;
import utils.ActionUtil;

public class GesturesTest extends Base {

        AppiumDriver driver;
        GesturesPage gesturesPage;
        ActionUtil actionUtil;

        @BeforeMethod
        public void setup() {
                driver = Capabilities("apiDemoApp");
                gesturesPage = new GesturesPage(driver);
                actionUtil = new ActionUtil(driver);
                gesturesPage.views.click();
        }

        @AfterMethod
        public void tearDown() {
                if (driver != null) {
                        driver.quit();
                }
        }

        @Test
        public void tapTest() {
                gesturesPage.expandableList.click();
                gesturesPage.customAdapter.click();
                actionUtil.tap(gesturesPage.peopleText);
        }

        @Test
        public void swipeTest() {
                gesturesPage.dateWidgets.click();
                gesturesPage.inline.click();
                actionUtil.swipe(gesturesPage.pickerTouchHelper("12"), gesturesPage.pickerTouchHelper("3"),
                                Duration.ofSeconds(1));
        }

        @Test
        public void scrollToElementTest() {
                gesturesPage.webView3.click();
        }

        @Test
        public void dragAndDropTest() throws InterruptedException {
                gesturesPage.dragAndDropBtn.click();
                Thread.sleep(1000);
                actionUtil.dragAndDrop(gesturesPage.dotBtn("1"), gesturesPage.dotBtn("2"), Duration.ofSeconds(2));
        }
}
