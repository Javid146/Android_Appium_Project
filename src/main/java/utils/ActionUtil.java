package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

import java.time.Duration;
import java.util.Collections;
import java.util.NoSuchElementException;

public class ActionUtil {

    private final AndroidDriver driver;
    private final PointerInput finger;

    public ActionUtil(AppiumDriver driver) {
        this.driver = (AndroidDriver) driver;
        // TAP WITH POINTERINPUT AND SEQUENCE
        this.finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
    }

    private int centerX(WebElement element) {
        return element.getLocation().getX() + element.getSize().getWidth() / 2;
    }

    private int centerY(WebElement element) {
        return element.getLocation().getY() + element.getSize().getHeight() / 2;
    }

    /*
     * TAP WITH DEPRECATED TOUCHACTION - WILL FAIL
     * TouchAction action = new TouchAction(driver);
     * action
     * .longPress(ElementOption.element(customAd))
     * .waitAction(WaitOptions.waitOptions(Duration.ofSeconds(2)))
     * .release().perform();
     * 
     * A Sequence is a list of actions that this finger will perform.
     * 1 → the sequence ID (just an identifier).
     * This sequence will define the steps needed to tap on the element
     */
    public void tap(WebElement element) {
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                centerX(element), centerY(element)));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(tap));
    }

    public void doubleTap(WebElement element) {
        tap(element);
        try {
            Thread.sleep(100); // brief pause between taps
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        tap(element);
    }

    public void longPress(WebElement element, Duration holdTime) {
        Sequence press = new Sequence(finger, 1);
        press.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                centerX(element), centerY(element)));
        press.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        press.addAction(new Pause(finger, holdTime));
        press.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(press));
    }

    public void swipe(WebElement startElement, WebElement endElement, Duration duration) {
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                centerX(startElement), centerY(startElement)));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(duration, PointerInput.Origin.viewport(),
                centerX(endElement), centerY(endElement)));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));
    }

    public void dragAndDrop(WebElement source, WebElement target, Duration duration) {
        swipe(source, target, duration);
    }

    public void scroll(int startX, int startY, int endX, int endY, Duration duration) {
        Sequence scroll = new Sequence(finger, 1);
        scroll.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(),
                startX, startY));
        scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        scroll.addAction(finger.createPointerMove(duration, PointerInput.Origin.viewport(), endX, endY));
        scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(scroll));
    }

    public void scrollToBottom() {
        int startX = driver.manage().window().getSize().width / 2;
        int startY = (int) (driver.manage().window().getSize().height * 0.8); // near bottom
        int endY = (int) (driver.manage().window().getSize().height * 0.2); // near top

        scroll(startX, startY, startX, endY, Duration.ofMillis(800));
    }

    public void scrollToTop() {
        int startX = driver.manage().window().getSize().width / 2;
        int startY = (int) (driver.manage().window().getSize().height * 0.2); // near top
        int endY = (int) (driver.manage().window().getSize().height * 0.8); // near bottom

        scroll(startX, startY, startX, endY, Duration.ofMillis(800));
    }

    public void scrollToElementCenter(By locator) {
        int viewportCenterX = driver.manage().window().getSize().width / 2;
        int viewportCenterY = driver.manage().window().getSize().height / 2;

        while (true) {
            try {
                WebElement element = driver.findElement(locator);

                int elementCenterX = centerX(element);
                int elementCenterY = centerY(element);

                scroll(viewportCenterX, viewportCenterY, elementCenterX, elementCenterY, Duration.ofMillis(800));
                break; // stop when found & scrolled
            } catch (NoSuchElementException e) {
                // Swipe down a bit and try again
                scroll(viewportCenterX, viewportCenterY + 400, viewportCenterX, viewportCenterY - 400,
                        Duration.ofMillis(800));
            }
        }
    }

    public void pressBack() {
        driver.pressKey(new KeyEvent(AndroidKey.BACK));
    }

    public void pressEnter() {
        driver.pressKey(new KeyEvent(AndroidKey.ENTER));
    }

    public void pressHome() {
        driver.pressKey(new KeyEvent(AndroidKey.HOME));
    }

}
