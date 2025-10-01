package pages.browserPages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class BrowserPage {

    AppiumDriver driver;

    public BrowserPage(AppiumDriver driver) {

        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
    }

    @AndroidFindBy(xpath = "(//android.widget.RelativeLayout)[2]")
    public WebElement relativeLayout;

    @AndroidFindBy(className = "android.widget.EditText")
    public WebElement editText;

    @AndroidFindBy(xpath = "//*[@text='OK']")
    public WebElement okBtn;

    public void loginProcess(String user, String password) {
        driver.findElement(By.cssSelector("input")).sendKeys(user);
        driver.findElement(By.id("m_login_password")).sendKeys(password);
        driver.findElement(By.cssSelector("[aria-label='Log in']")).click();
    }
}
