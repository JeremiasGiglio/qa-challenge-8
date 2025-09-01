package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Helper class to handle browser‑level pop‑ups that may interfere with
 * automation.  Currently provides a method to dismiss Chrome's
 * "Change your password" warning dialog that appears when a known
 * compromised password is used.  If the dialog is not present, the
 * method exits silently.
 */
public class PopupHandler {

    private PopupHandler() {
        // Utility class; prevent instantiation
    }

    /**
     * Attempt to dismiss the Chrome password breach warning dialog.  This
     * dialog appears as a modal overlay and contains an "OK" button.
     *
     * @param driver the WebDriver instance controlling the browser
     */
    public static void dismissPasswordBreachPopup(WebDriver driver) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            WebElement okButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[@role='dialog']//button[normalize-space()='OK']")
                    )
            );
            okButton.click();
            // Wait for dialog to disappear
            wait.until(ExpectedConditions.invisibilityOf(okButton));
        } catch (Exception ignored) {
            // Dialog not present; nothing to do
        }
    }
}