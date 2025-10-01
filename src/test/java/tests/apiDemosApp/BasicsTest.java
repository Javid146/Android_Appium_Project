package tests.apiDemosApp;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import base.Base;
import io.appium.java_client.AppiumDriver;
import pages.apiDemosAppPages.BasicsPage;

public class BasicsTest extends Base {

    AppiumDriver driver;
    BasicsPage basicsPage;

    @BeforeMethod
    public void setup() {
        // System gets GeneralStoreApp key value from global.properties and uses in
        // base.java Capabilites
        driver = Capabilities("apiDemoApp");
        basicsPage = new BasicsPage(driver);
    }

    @Test
    public void test() {

        basicsPage.preference.click();
        basicsPage.prefDependencies.click();
        basicsPage.checkbox.click();
        basicsPage.relativeLayout.click();
        basicsPage.editText.sendKeys("cucu");
        basicsPage.okBtn.click();
    }
}
