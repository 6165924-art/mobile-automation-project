package settingsPageObject;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class SettingsSystemPage {

    AndroidDriver driver;
    WebDriverWait wait;

    By navigateUpButton = By.xpath(
            "//android.widget.ImageButton[@content-desc='Navigate up']"
    );

    public SettingsSystemPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickNavigateUp() {
        WebElement navUpButton = wait.until(
                ExpectedConditions.elementToBeClickable(navigateUpButton)
        );
        navUpButton.click();
    }
}