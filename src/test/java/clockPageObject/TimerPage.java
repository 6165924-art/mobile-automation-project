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

    private WebElement getTimeDisplay() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.google.android.deskclock:id/timer_time")));
    }

    private WebElement getStartButton() {
        return driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_start"));
    }

    private WebElement getDigit(String digit) {
        return driver.findElement(AppiumBy.id("com.google.android.deskclock:id/timer_setup_digit_" + digit));
    }

    public void clickTimerTab() {
        System.out.println("🔍 מחפש את Timer Tab...");
        WebElement timerTab = getTimerTab();
        timerTab.click();
        System.out.println("✅ לחצתי על Timer Tab");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void enterTime(String time) {
        System.out.println("🔍 מזין זמן: " + time);
        String digits = time.replaceAll("[^0-9]", "");
        for (char digit : digits.toCharArray()) {
            getDigit(String.valueOf(digit)).click();
            System.out.println("✅ לחצתי על ספרה: " + digit);
        }
    }

    public void verifyTimeEntered(String expectedTime) {
        System.out.println("🔍 בודק את הזמן שהוכנס...");
        String displayedTime = getTimeDisplay().getText();
        System.out.println("📱 הזמן המוצג: " + displayedTime);

        if (!displayedTime.contains(expectedTime.split(":")[0])) {
            throw new AssertionError("❌ הזמן לא נקלט כראוי!");
        }
        System.out.println("✅ הזמן נקלט בהצלחה: " + displayedTime);
    }

    public void clickStartButton() {
        System.out.println("🔍 מחפש את Start Button...");
        getStartButton().click();
        System.out.println("✅ הטיימר הופעל");
    }

    public void waitAndVerifyTimerUpdated(long seconds) {
        System.out.println("🔍 בודק אם הטיימר מתקדם...");
        String timeBeforeWait = getTimeDisplay().getText();
        System.out.println("⏱️  הזמן לפני ההמתנה: " + timeBeforeWait);

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String timeAfterWait = getTimeDisplay().getText();
        System.out.println("⏱️  הזמן אחרי ההמתנה: " + timeAfterWait);

        if (timeBeforeWait.equals(timeAfterWait)) {
            throw new AssertionError("❌ הטיימר לא התקדם!");
        }
        System.out.println("✅ הטיימר התקדם בהצלחה!");
    }
}