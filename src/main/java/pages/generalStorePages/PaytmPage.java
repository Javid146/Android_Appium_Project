package pages.generalStorePages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import utils.ActionUtil;
import utils.WaitUtil;

public class PaytmPage {

    AppiumDriver driver;
    WaitUtil waitUtil;
    ActionUtil actionUtil;

    public PaytmPage(AppiumDriver driver) {
        this.driver = driver;
        waitUtil = new WaitUtil(driver);
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        actionUtil = new ActionUtil(this.driver);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Allow\")")
    public WebElement allow;
}
