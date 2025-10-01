package pages.apiDemosAppPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import java.time.Duration;

public class BasicsPage {

    public BasicsPage(AppiumDriver driver) {
        // AppiumFieldDecorator is needed when using Page Factory with Appium mobile
        // elements
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Preference']")
    public WebElement preference;

    @AndroidFindBy(id = "android:id/checkbox")
    public WebElement checkbox;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='3. Preference dependencies']")
    public WebElement prefDependencies;

    @AndroidFindBy(xpath = "(//android.widget.RelativeLayout)[2]")
    public WebElement relativeLayout;

    @AndroidFindBy(className = "android.widget.EditText")
    public WebElement editText;

    @AndroidFindBy(xpath = "//*[@text='OK']")
    public WebElement okBtn;
}
