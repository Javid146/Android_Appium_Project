package tests.chromeBrowserTests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import io.appium.java_client.AppiumDriver;
import pages.browserPages.BrowserPage;
import utils.ActionUtil;

public class BrowserTest extends Base {

    AppiumDriver driver;
    BrowserPage browserPage;
    ActionUtil actionUtil;

    @BeforeMethod
    public void setup() {
        driver = Capabilities("chrome");
        actionUtil = new ActionUtil(driver);
        browserPage = new BrowserPage(driver);
        driver.get("http://fb.com");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void test() {
        browserPage.loginProcess("hi", "cucu");
    }
}


/**
 * 1. Checked Appium drivers:
 *      appium driver list
 *    → confirmed 'uiautomator2' is installed.
 *
 * 2. Did NOT install Chrome via APK or Play Store.
 *    Instead, downloaded ChromeDriver matching the emulator's Chrome version
 *    (Chrome 133.0.6943) directly from the Chrome for Testing site:
 *      https://googlechromelabs.github.io/chrome-for-testing/
 *
 * 3. Extracted the downloaded zip to get 'chromedriver.exe'.
 *
 * 4. Added the path to chromedriver in the Java code:
 *      options.setChromedriverExecutable(
 *          "C:/Users/Dell/OneDrive/Desktop/QA Skills/Appium/chromedriver-win64/chromedriver.exe"
 *      );
 *
 * 5. Created JSON capabilities for Appium Inspector:
 *    {
 *      "platformName": "Android",
 *      "appium:deviceName": "Pixel_9",
 *      "appium:automationName": "UiAutomator2",
 *      "appium:browserName": "Chrome",
 *      "appium:newCommandTimeout": 25
 *    }
 *
 * 6. Loaded the JSON in Appium Inspector and started the session.
 *
 * 7. Appium successfully launched Chrome on the emulator.
 */

 
/*
 * Why you see chrome-native://newtab/
 * 
 * When you open Chrome on an Android emulator and go to chrome://inspect →
 * Remote Target, each Chrome tab shows as a “remote target.”
 * 
 * The default tab is usually chrome-native://newtab/ — this is just the empty
 * new tab page.
 * 
 * If you click “Open tab with URL” in this UI, it should open a new tab on the
 * emulator with the URL you type.
 * 
 * Option A — Manual inspection:
 * 
 * Close Appium session for Chrome.
 * 
 * Open Chrome manually on the emulator.
 * 
 * Go to your laptop → chrome://inspect → connect to the emulator tab.
 * 
 * Now you can inspect elements and navigate freely.
 * 
 * 
 * How to fix / reliably see remote targets
 * 
 * Launch Chrome manually on the emulator first (don’t use Appium).
 * 
 * Make sure Developer Options → USB debugging → Enable Web Debugging is on.
 * 
 * On your laptop, open Chrome → chrome://inspect → click “Configure…” → add
 * your adb device/port.
 * 
 * Open a webpage in Chrome on the emulator → tab should appear in Remote
 * Target.
 * 
 * 
 * 
 * 
 * Here’s how you normally get Developer Options → USB debugging in the
 * emulator:
 * 
 * Open Settings app on the emulator.
 * (The grey gear icon, just like a real phone.)
 * 
 * Scroll to About emulated device (sometimes called About phone).
 * 
 * Tap Build number 7 times quickly.
 * → You’ll see a toast: “You are now a developer!”
 * 
 * Go back → now there’s a new menu: System → Developer options (or sometimes
 * directly under Settings).
 * 
 * Inside Developer options, enable:
 * 
 * USB debugging
 */