package utilities;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class WaitUtils {

    private  WebDriverWait wait;

    public WaitUtils(WebDriver driver) {// constructor to initialize the WebDriver and WebDriverWait
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebElement waitForElementVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForElementClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement until(ExpectedCondition<WebElement> webElementExpectedCondition) {
        return wait.until(webElementExpectedCondition);
    }
    // <<< Add this method for small pauses >>>
    public void waitMillis(long millis) {
        try {
            Thread.sleep(millis);// Pause the thread for the specified milliseconds
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }



}