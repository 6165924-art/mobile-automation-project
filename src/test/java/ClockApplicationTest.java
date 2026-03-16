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

import static org.junit.jupiter.api.Assertions.*;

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
        options.setNoReset(false);
        options.setNewCommandTimeout(Duration.ofSeconds(150));
    }

    @BeforeEach
    public void loadDriver() throws MalformedURLException {
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // ✅ דרישה 1: בדיקה שהאפליקציה עלתה
        assertTrue(driver.getCurrentPackage().equals("com.google.android.deskclock"),
                "האפליקציה לא עלתה כראוי");
    }

    @AfterEach
    public void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void timerTest() {
        TimerPage timerPage = new TimerPage(driver);

        // ✅ דרישה 2: לחיצה על טימר
        timerPage.clickTimerTab();

        // ✅ דרישה 3: הגדרת שעה
        timerPage.enterTime("01:00");

        // ✅ דרישה 4: בדיקה שהספרות נקלטו כראוי
        String timeEntered = timerPage.getTimeDisplayText();
        assertTrue(timeEntered.contains("1 minute"),
                "הזמן לא נקלט כראוי! קיבלנו: " + timeEntered);

        // ✅ דרישה 5: לחיצה על הפעלת הטימר
        timerPage.clickStartButton();

        // ✅ דרישה 6: המתנה 30 שניות ובדיקה שהשעה מעודכנת
        String timeBefore = timerPage.getTimeDisplayAfterStartText();

        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String timeAfter = timerPage.getTimeDisplayAfterStartText();
        assertNotEquals(timeBefore, timeAfter,
                "הטיימר לא התקדם! עדיין: " + timeAfter);
    }
}
