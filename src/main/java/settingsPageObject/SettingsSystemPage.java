// src/main/java/settingsPageObject/SettingsSystemPage.java

package settingsPageObject;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object - תפריט System
 */
public class SettingsSystemPage {

    AndroidDriver driver;
    WebDriverWait wait;

    // Locators
    By deviceAboutLocator = By.xpath(
            "//android.widget.TextView[@text='About phone' or @text='Device About']"
    );

    public SettingsSystemPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * צעד 4: לחץ על Device About
     */
    public void clickOnDeviceAbout() {
        System.out.println("→ לחץ על Device About...");

        try {
            WebElement deviceAboutElement = wait.until(
                    ExpectedConditions.elementToBeClickable(deviceAboutLocator)
            );
            deviceAboutElement.click();
            System.out.println("✓ לחצנו על Device About בהצלחה");
        } catch (Exception e) {
            System.err.println("✗ לא הצלחנו ללחוץ על Device About");
            throw new RuntimeException(e);
        }
    }

    /**
     * צעד 5: ודאי שעלה דף Device About
     */
    public boolean isDeviceAboutPageDisplayed() {
        System.out.println("→ בודק אם דף Device About נטען...");

        try {
            // חפש אלמנטים שמצביעים שאנו בדף Device About
            By pageTitle = By.xpath(
                    "//android.widget.TextView[@text='About phone' or @text='Device About']"
            );
            WebElement element = wait.until(
                    ExpectedConditions.presenceOfElementLocated(pageTitle)
            );
            System.out.println("✓ דף Device About נטען בהצלחה");
            return true;
        } catch (Exception e) {
            System.out.println("✗ דף Device About לא נטען");
            return false;
        }
    }
}