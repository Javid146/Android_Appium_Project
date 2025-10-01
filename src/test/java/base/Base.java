package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Properties;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class Base {

    public static AppiumDriver driver;

    public static AppiumDriver Capabilities(String appName) {

        Properties prop = new Properties();

        try (FileInputStream fileInputStream = new FileInputStream(
                System.getProperty("user.dir") + "/src/main/resources/global.properties")) {
            prop.load(fileInputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        String device = prop.getProperty("device", "Pixel_9");
        String chromeDriverPath = prop.getProperty("chromeDriverPath");
        String noResetStr = prop.getProperty("noReset", "false");

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(device)
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                .setNewCommandTimeout(Duration.ofSeconds(60));
        options.setCapability("adbExecTimeout", 60000);

        /*
         * If noReset is true, Appium will not reset app state between sessions.
         * This means:
         * - The app won't be reinstalled
         * - Cached data, logged-in state, preferences, etc. will be preserved
         * Useful when testing flows that require prior login or setup
         */
        if (Boolean.parseBoolean(noResetStr)) {
            options.setNoReset(true);
        }

        if (appName.contains("chrome")) {
            // Chrome browser automation
            options.withBrowserName("Chrome");
            options.setChromedriverExecutable(chromeDriverPath);
        } else {
            String appConfigValue = prop.getProperty(appName); // could be .apk file or package name
            String appActivity = prop.getProperty("appActivity");

            if (appConfigValue != null && appConfigValue.endsWith(".apk")) {
                // This is a local APK
                File folderPath = new File("apps_resources");
                File appFile = new File(folderPath, appConfigValue);
                options.setApp(appFile.getAbsolutePath());

                /*
                 * if appActivity is related to tested app then setAppActivity(), otherwise
                 * ignore appActivity for current app
                 */
                if (appActivity != null && appActivity.contains(appConfigValue)) {
                    options.setAppActivity(appActivity);
                }

            } else {
                // This is an installed app (like Paytm)
                options.setAppPackage(appConfigValue);

                /*
                 * AppActivity is entry point of the app. There
                 * are many activities on app.
                 * you get activity package on
                 * emulator by searching any
                 * installed app's name in APK
                 * Info app in emulator
                 * download apk info app from google play to emulator. After that it will
                 * contain all the apps' activity packages you install on emulator. inspect
                 * exact activity page of app by opening appium inspector with appActivity key
                 * added in desired capability of that page. e.g "appActivity":
                 * "net.one97.paytm.landingpage.activity.AJRMainActivity"
                 */
                if (appActivity != null && !appActivity.isEmpty()) {
                    options.setAppActivity(appActivity);
                } else {
                    throw new RuntimeException("Missing 'appActivity' in properties for installed app.");
                }
            }

            // Hybrid apps may still need chromedriver
            if (chromeDriverPath != null && !chromeDriverPath.isEmpty()) {
                options.setChromedriverExecutable(chromeDriverPath);
            }
        }

        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);
            System.out.println("✅ Appium session started successfully!");
        } catch (MalformedURLException e) {
            System.err.println("❌ Invalid Appium server URL");
            e.printStackTrace();
        }
        return driver;
    }
}
