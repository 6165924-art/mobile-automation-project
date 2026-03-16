package settingsPageObject;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.List;
import java.util.Arrays;

public class SettingsMainPage {

    AndroidDriver driver;
    WebDriverWait wait;

    public SettingsMainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickMenuItem(SettingsMenuItems menuItem) {
        try {
            WebElement element = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath(menuItem.getXpath()))
            );
            element.click();
        } catch (Exception e) {
            scrollToElement(By.xpath(menuItem.getXpath()));
            WebElement element = wait.until(
                    ExpectedConditions.elementToBeClickable(By.xpath(menuItem.getXpath()))
            );
            element.click();
        }
    }

    private void scrollToElement(By locator) {
        boolean found = false;
        int maxScrolls = 5;

        for (int i = 0; i < maxScrolls && !found; i++) {
            try {
                driver.findElement(locator);
                found = true;
                return;
            } catch (Exception e) {
                scrollDown();
            }
        }

        if (!found) {
            throw new RuntimeException("Element not found");
        }
    }

    private void scrollDown() {
        int screenHeight = driver.manage().window().getSize().getHeight();
        int screenWidth = driver.manage().window().getSize().getWidth();

        int startX = screenWidth / 2;
        int startY = (int) (screenHeight * 0.7);
        int endX = screenWidth / 2;
        int endY = (int) (screenHeight * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 0);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }

    public boolean isSystemMenuOpened() {
        try {
            By systemSubItems = By.xpath(
                    "//android.widget.FrameLayout[@content-desc=\"System\"]"
            );
            List<WebElement> elements = driver.findElements(systemSubItems);
            return !elements.isEmpty();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAboutEmulatedDevicePageDisplayed() {
        try {
            By pageIndicator = By.xpath(
                    "//android.widget.FrameLayout[@content-desc='About emulated device']"
            );
            WebElement element = wait.until(
                    ExpectedConditions.presenceOfElementLocated(pageIndicator)
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
