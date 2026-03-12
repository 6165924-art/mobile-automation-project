// src/main/java/settingsPageObject/DeviceAboutPage.java

package settingsPageObject;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object - דף About Phone
 */
public class DeviceAboutPage {

    AndroidDriver driver;
    WebDriverWait wait;

    // Locators
    By pageTitle = By.xpath("//android.widget.TextView[@text='About phone']");

    public DeviceAboutPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * בדוק אם הדף בעל כל המידע הנכון
     */
    public boolean isPageValid() {
        System.out.println("→ בודק תוקף דף About Phone...");
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(pageTitle));
            System.out.println("✓ דף About Phone תקף");
            return true;
        } catch (Exception e) {
            System.out.println("✗ דף About Phone לא תקף");
            return false;
        }
    }
}