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
                AppiumBy.xpath("//android.widget.TextView[@content-desc and contains(@content-desc, 'hour')]")));
    }

    private WebElement getTimeDisplayAfterStart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("com.google.android.deskclock:id/timer_text")));
    }

    private WebElement getStartButton() {
        return driver.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc='Start']"));
    }

    private WebElement getDigit(String digit) {
        return driver.findElement(AppiumBy.xpath("//*[@text='" + digit + "']"));
    }

    public void clickTimerTab() {
        getTimerTab().click();
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void enterTime(String time) {
        String digits = time.replaceAll("[^0-9]", "");
        for (char digit : digits.toCharArray()) {
            getDigit(String.valueOf(digit)).click();
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public String getTimeDisplayText() {
        return getTimeDisplay().getAttribute("content-desc");
    }

    public void clickStartButton() {
        getStartButton().click();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public String getTimeDisplayAfterStartText() {
        return getTimeDisplayAfterStart().getAttribute("content-desc");
    }
}
