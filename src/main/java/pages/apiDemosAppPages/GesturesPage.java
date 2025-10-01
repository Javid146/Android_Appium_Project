package pages.apiDemosAppPages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import java.time.Duration;

public class GesturesPage {

    AppiumDriver driver;

    // Constructor
    public GesturesPage(AppiumDriver driver) {
        // AppiumFieldDecorator is needed when using Page Factory with Appium mobile
        // elements
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Views\")")
    public WebElement views;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"Expandable Lists\")")
    public WebElement expandableList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"1. Custom Adapter\"]")
    public WebElement customAdapter;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"People Names\")")
    public WebElement peopleText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Date Widgets\"]")
    public WebElement dateWidgets;

    @AndroidFindBy(uiAutomator = "new UiSelector().description(\"2. Inline\")")
    public WebElement inline;

    @AndroidFindBy(uiAutomator = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"WebView3\"))")
    public WebElement webView3;

    @AndroidFindBy(accessibility = "Drag and Drop")
    public WebElement dragAndDropBtn;

    public WebElement pickerTouchHelper(String digit) {
        return driver.findElement(AppiumBy.xpath(
                "//android.widget.RadialTimePickerView.RadialPickerTouchHelper[@content-desc=\"" + digit + "\"]"));
    }

    public WebElement dotBtn(String digit) {
        return driver.findElement(AppiumBy.id("io.appium.android.apis:id/drag_dot_" + digit));
    }
}