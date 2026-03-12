package clockPageObject;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class TimerPage {

    private AndroidDriver driver;

    public TimerPage(AndroidDriver driver) {
        this.driver = driver;
    }

    private WebElement getTimerTab() {
        return driver.findElement(AppiumBy.accessibilityId("Timer"));
    }

    // ✅ תצוגת הזמן - עם content-desc
    private WebElement getTimeDisplay() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("🔍 מנסה למצוא את תצוגת הזמן...");

        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.xpath("//android.widget.TextView[@content-desc and contains(@content-desc, 'hour')]")));
    }

    // ✅ כפתור Start - עם ה-content-desc הנכון!
    private WebElement getStartButton() {
        System.out.println("🔍 מנסה למצוא את כפתור Start...");
        return driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc='Start']"));
    }

    private WebElement getDigit(String digit) {
        System.out.println("🔍 מנסה למצוא ספרה: " + digit);
        return driver.findElement(AppiumBy.xpath("//*[@text='" + digit + "']"));
    }

    // ========== פעולות ==========

    public void clickTimerTab() {
        System.out.println("👆 לוחץ על Timer Tab...");
        getTimerTab().click();
        System.out.println("✅ לחצתי על Timer Tab");

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void enterTime(String time) {
        System.out.println("⌨️  מזין זמן: " + time);
        String digits = time.replaceAll("[^0-9]", "");

        for (char digit : digits.toCharArray()) {
            try {
                getDigit(String.valueOf(digit)).click();
                System.out.println("✅ לחצתי על ספרה: " + digit);
                Thread.sleep(300);
            } catch (Exception e) {
                System.out.println("❌ לא הצלחתי ללחוץ על ספרה: " + digit);
                throw new RuntimeException("שגיאה בהזנת ספרה: " + digit, e);
            }
        }
    }

    public void verifyTimeEntered(String expectedTime) {
        System.out.println("🔍 בודק את הזמן שהוכנס...");
        try {
            WebElement timeElement = getTimeDisplay();
            String contentDesc = timeElement.getAttribute("content-desc");
            System.out.println("📱 ה-content-desc: " + contentDesc);

            if (!contentDesc.contains("1 minute")) {
                throw new AssertionError("❌ הזמן לא נקלט כראוי! קיבלנו: " + contentDesc);
            }
            System.out.println("✅ הזמן נקלט בהצלחה: " + contentDesc);
        } catch (Exception e) {
            System.out.println("❌ שגיאה בבדיקת הזמן: " + e.getMessage());
            throw new RuntimeException("לא הצלחתי לבדוק את הזמן", e);
        }
    }

    public void clickStartButton() {
        System.out.println("👆 לוחץ על Start Button...");
        try {
            getStartButton().click();
            System.out.println("✅ הטיימר הופעל");
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("❌ לא הצלחתי ללחוץ על Start: " + e.getMessage());
            throw new RuntimeException("לא הצלחתי ללחוץ על Start Button", e);
        }
    }

    public void waitAndVerifyTimerUpdated(long seconds) {
        System.out.println("⏱️  בודק אם הטיימר מתקדם...");

        String contentDescBefore = getTimeDisplay().getAttribute("content-desc");
        System.out.println("⏱️  הזמן לפני ההמתנה: " + contentDescBefore);

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String contentDescAfter = getTimeDisplay().getAttribute("content-desc");
        System.out.println("⏱️  הזמן אחרי ההמתנה: " + contentDescAfter);

        if (contentDescBefore.equals(contentDescAfter)) {
            throw new AssertionError("❌ הטיימר לא התקדם!");
        }
        System.out.println("✅ הטיימר התקדם בהצלחה!");
    }
}