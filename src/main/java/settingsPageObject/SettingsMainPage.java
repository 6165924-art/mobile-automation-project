// src/main/java/settingsPageObject/SettingsMainPage.java

package settingsPageObject;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Arrays;

/**
 * Page Object - עמוד ראשי של Settings
 */
public class SettingsMainPage {

    AndroidDriver driver;
    WebDriverWait wait;

    // Locators
    By systemMenuLocator = By.xpath("//android.widget.TextView[@text='System']");

    public SettingsMainPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * צעד 3: גללי עד System ולחץ עליו
     */
    public void clickOnSystemMenu() {
        System.out.println("→ גללי עד System ולחץ עליו...");

        try {
            // אם האלמנט כבר גלוי, לחץ ישירות
            WebElement systemElement = wait.until(
                    ExpectedConditions.elementToBeClickable(systemMenuLocator)
            );
            systemElement.click();
            System.out.println("✓ לחצנו על System בהצלחה");
        } catch (Exception e) {
            // אם אתה צריך גלילה - השתמש ב-scrollToElement
            System.out.println("→ אלמנט לא גלוי, מתחיל בגלילה...");
            scrollToElement(systemMenuLocator);

            try {
                WebElement systemElement = wait.until(
                        ExpectedConditions.elementToBeClickable(systemMenuLocator)
                );
                systemElement.click();
                System.out.println("✓ לחצנו על System אחרי גלילה");
            } catch (Exception e2) {
                throw new RuntimeException("לא הצלחנו ללחוץ על System: " + e2.getMessage());
            }
        }
    }

    /**
     * גללי עד לאלמנט מסוים - שיטה תואמת ל-Appium חדש
     */
    private void scrollToElement(By locator) {
        System.out.println("→ גללי עד לאלמנט...");

        boolean found = false;
        int maxScrolls = 5;

        for (int i = 0; i < maxScrolls && !found; i++) {
            try {
                driver.findElement(locator);
                found = true;
                System.out.println("✓ אלמנט נמצא");
                return;
            } catch (Exception e) {
                // גללי למטה באמצעות W3C Actions
                scrollDown();
                System.out.println("→ גללתי עוד... (חזרה " + (i + 1) + "/" + maxScrolls + ")");
            }
        }

        if (!found) {
            throw new RuntimeException("לא הצלחנו למצוא את האלמנט אחרי " + maxScrolls + " ניסיונות");
        }
    }

    /**
     * גללי למטה באמצעות W3C Actions (PointerInput)
     * זו השיטה שתומכת בגרסאות חדשות של Appium
     */
    private void scrollDown() {
        // קבל גודל מסך
        int screenHeight = driver.manage().window().getSize().getHeight();
        int screenWidth = driver.manage().window().getSize().getWidth();

        // נקודת התחלה - אמצע המסך למעלה
        int startX = screenWidth / 2;
        int startY = (int) (screenHeight * 0.6);

        // נקודת סיום - אמצע המסך למטה
        int endX = screenWidth / 2;
        int endY = (int) (screenHeight * 0.2);

        // צור W3C Action
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence sequence = new Sequence(finger, 0);
        sequence.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, endY));
        sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(sequence));
    }

    /**
     * ודאי שנכנסנו לתפריט SYSTEM
     */
    public boolean isSystemMenuOpened() {
        System.out.println("→ בודק אם תפריט System פתוח...");
        try {
            // חפש כל אלמנט שמצביע שאנו בתפריט System
            By systemPageHeader = By.xpath(
                    "//android.widget.FrameLayout[@content-desc=\"System\"]"
            );
            WebElement element = wait.until(
                    ExpectedConditions.presenceOfElementLocated(systemPageHeader)
            );
            System.out.println("✓ תפריט System פתוח בהצלחה");
            return true;
        } catch (Exception e) {
            System.out.println("✗ תפריט System לא פתוח");
            return false;
        }
    }
}