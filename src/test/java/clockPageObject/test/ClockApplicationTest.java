package clockPageObject.test;

import clockPageObject.TimerPage;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ClockApplicationTest {

    static UiAutomator2Options options;
    AndroidDriver driver;

    @BeforeAll
    public static void defineCapability() {
        options = new UiAutomator2Options();
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setPlatformName("Android");
        options.setPlatformVersion("15");
        options.setAppPackage("com.google.android.deskclock");
        options.setAppActivity("com.android.deskclock.DeskClock");
        options.setNoReset(false);  // ✅ שנו ל-false כדי לנקות את האפליקציה כל פעם
        options.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void loadDriver() throws MalformedURLException {
        System.out.println("🚀 פותח את אמולטור...");
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // חכה שנייה שהאפליקציה תעלה
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("✅ אמולטור פתוח");
    }

    @AfterEach
    public void closeDriver() {
        System.out.println("🛑 סוגר את אמולטור...");
        if (driver != null) {
            driver.quit();
        }
        System.out.println("✅ אמולטור סגור");
    }

    @Test
    public void timerTest() {
        System.out.println("\n========== התחלת בדיקה ==========");

        TimerPage timerPage = new TimerPage(driver);

        timerPage.clickTimerTab();
        timerPage.enterTime("01:00");
        timerPage.verifyTimeEntered("01:00");
        timerPage.clickStartButton();
        timerPage.waitAndVerifyTimerUpdated(30);

        System.out.println("========== סיום בדיקה בהצלחה! ==========\n");
    }
}