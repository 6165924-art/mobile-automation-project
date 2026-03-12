import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebElement;
import java.net.URL;
import java.time.Duration;

public class ChromeApplicationTest {

    public static void main(String[] args) {
        AndroidDriver driver = null;  // ✅ בלי type parameters
        try {
            UiAutomator2Options options = new UiAutomator2Options()
                    .setPlatformName("Android")
                    .setPlatformVersion("15")
                    .setDeviceName("emulator-5554")
                    .setAppPackage("com.google.android.deskclock")
                    .setAppActivity("com.android.deskclock.DeskClock")
                    .setAutomationName("UiAutomator2")
                    .setNoReset(false)
                    .setFullReset(false);

            driver = new AndroidDriver(new URL("http://localhost:4723/wd/hub"), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            System.out.println("✅ אפליקציית השעון נפתחה בהצלחה!");

        } catch (Exception e) {
            System.err.println("❌ שגיאה: " + e.getMessage());
            e.printStackTrace();
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }
}