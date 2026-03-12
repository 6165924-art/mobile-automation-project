// src/test/java/SettingsApplicationTest.java

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import settingsPageObject.SettingsMainPage;
import settingsPageObject.SettingsSystemPage;
import settingsPageObject.DeviceAboutPage;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test Class - ניסיון ניווט לדף Device About דרך תפריט System
 */
@DisplayName("Settings App - Navigation Test")
public class SettingsApplicationTest {

    static UiAutomator2Options options;
    AndroidDriver driver;

    // ═══════════════════════════════════════════════════════════════════════════════
    // BEFORE ALL - הגדרת Capabilities פעם אחת לכל ה-Tests
    // ═══════════════════════════════════════════════════════════════════════════════

    @BeforeAll
    public static void defineCapability() {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║           הגדרת Capabilities לאפליקציית Settings                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        options = new UiAutomator2Options();

        // Device Settings
        options.setDeviceName("emulator-5554");
        System.out.println("✓ Device Name: emulator-5554");

        options.setAutomationName("UiAutomator2");
        System.out.println("✓ Automation Name: UiAutomator2");

        options.setPlatformName("Android");
        System.out.println("✓ Platform Name: Android");

        options.setPlatformVersion("15");
        System.out.println("✓ Platform Version: 15");

        // App Settings
        options.setAppPackage("com.android.settings");
        System.out.println("✓ App Package: com.android.settings");

        options.setAppActivity("com.android.settings.Settings");
        System.out.println("✓ App Activity: com.android.settings.Settings");

        // Additional Options
        options.setNoReset(true);
        System.out.println("✓ No Reset: true (לא מחקי נתונים)");

        options.setNewCommandTimeout(Duration.ofSeconds(150));
        System.out.println("✓ Command Timeout: 150 seconds");

        System.out.println();
        System.out.println("✓✓✓ Capabilities הוגדרו בהצלחה ✓✓✓");
        System.out.println();
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // BEFORE EACH - אתחול Driver לפני כל Test
    // ═══════════════════════════════════════════════════════════════════════════════

    @BeforeEach
    public void loadDriver() throws MalformedURLException {
        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║             צעד 1️⃣  : העלי את אפליקציית Settings                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println("✓ AndroidDriver אותחל בהצלחה");
            System.out.println("✓ Appium Server URL: http://127.0.0.1:4723/wd/hub");
            System.out.println("✓ אפליקציית Settings הועלתה בהצלחה");
            System.out.println();

        } catch (MalformedURLException e) {
            System.err.println("✗ שגיאה ב-URL: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            System.err.println("✗ שגיאה בטעינת Driver: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // AFTER EACH - סגירת Driver אחרי כל Test
    // ═══════════════════════════════════════════════════════════════════════════════

    @AfterEach
    public void closeDriver() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                          סגירת Driver                                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        if (driver != null) {
            driver.quit();
            System.out.println("✓ Driver סגור בהצלחה");
            System.out.println("✓ החיבור ל-Appium סגור");
            System.out.println();
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // TEST - הניסיון הראשי: ניווט ל-Device About
    // ═══════════════════════════════════════════════════════════════════════════════

    @Test
    @DisplayName("ניווט לדף Device About דרך תפריט System")
    public void navigateToDeviceAboutTest() {

        // ═════════════════════════════════════════════════════════════════════════
        // צעד 2️⃣ : בחר פריט מהתפריט הראשי (System)
        // ═════════════════════════════════════════════════════════════════════════

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║         צעד 2️⃣  : בחר פריט מהתפריט הראשי - SYSTEM                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        // צור Page Object עבור SettingsMainPage
        SettingsMainPage mainPage = new SettingsMainPage(driver);
        System.out.println("✓ SettingsMainPage Page Object נוצר");
        System.out.println();

        // ═════════════════════════════════════════════════════════════════════════
        // צעד 3️⃣ : גללי עד System ולחץ עליו
        // ═════════════════════════════════════════════════════════════════════════

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║            צעד 3️⃣  : גללי עד System ולחץ עליו                              ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        mainPage.clickOnSystemMenu();

        // חכה טיפה לטעינת תפריט System
        System.out.println("→ חכה 2 שניות לטעינת דף System...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("✗ שגיאה בהמתנה: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ═════════════════════════════════════════════════════════════════════════
        // בדוק שנכנסנו לתפריט SYSTEM
        // ═════════════════════════════════════════════════════════════════════════

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                     ✓ בדיקה: נכנסנו לתפריט SYSTEM                         ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        boolean isSystemMenuOpened = mainPage.isSystemMenuOpened();

        if (isSystemMenuOpened) {
            System.out.println("✓✓✓ בדיקה עברה בהצלחה - תפריט System פתוח!");
            System.out.println();
        } else {
            System.err.println("✗✗✗ בדיקה נכשלה - תפריט System לא פתוח!");
            System.out.println();
            throw new AssertionError("תפריט System לא פתוח כמצופה");
        }

        assertTrue(isSystemMenuOpened, "תפריט System צריך להיות פתוח");

        // ═════════════════════════════════════════════════════════════════════════
        // צעד 4️⃣ : בתפריט שנפתח לחץ על Device About
        // ═════════════════════════════════════════════════════════════════════════

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║       צעד 4️⃣  : בתפריט שנפתח לחץ על Device About                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        // צור Page Object עבור SettingsSystemPage
        SettingsSystemPage systemPage = new SettingsSystemPage(driver);
        System.out.println("✓ SettingsSystemPage Page Object נוצר");
        System.out.println();

        // לחץ על Device About
        systemPage.clickOnDeviceAbout();

        // חכה טיפה לטעינת דף Device About
        System.out.println("→ חכה 2 שניות לטעינת דף Device About...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.err.println("✗ שגיאה בהמתנה: " + e.getMessage());
            e.printStackTrace();
        }
        System.out.println();

        // ═════════════════════════════════════════════════════════════════════════
        // צעד 5️⃣ : ודאי שעלה דף Device About
        // ═════════════════════════════════════════════════════════════════════════

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                  ✓ בדיקה: דף Device About נטען                           ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();

        boolean isDeviceAboutDisplayed = systemPage.isDeviceAboutPageDisplayed();

        if (isDeviceAboutDisplayed) {
            System.out.println("✓✓✓ בדיקה עברה בהצלחה - דף Device About נטען!");
            System.out.println();
        } else {
            System.err.println("✗✗✗ בדיקה נכשלה - דף Device About לא נטען!");
            System.out.println();
            throw new AssertionError("דף Device About צריך להיות מוצג");
        }

        assertTrue(isDeviceAboutDisplayed, "דף Device About צריך להיות מוצג");

        // ═════════════════════════════════════════════════════════════════════════
        // סיכום התוצאות
        // ═════════════════════════════════════════════════════════════════════════

        System.out.println("╔════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                       ✓✓✓ כל הצעדים עברו בהצלחה! ✓✓✓                      ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║  צעד 1️⃣  : העלי את אפליקציית Settings ✓                                   ║");
        System.out.println("║  צעד 2️⃣  : בחר פריט מהתפריט הראשי (System) ✓                               ║");
        System.out.println("║  צעד 3️⃣  : גללי עד System ולחץ עליו ✓                                       ║");
        System.out.println("║  צעד 4️⃣  : בתפריט שנפתח לחץ על Device About ✓                              ║");
        System.out.println("║  צעד 5️⃣  : ודאי שעלה דף Device About ✓                                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }
}