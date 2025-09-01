package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class for all page objects. It provides common functionality
 * such as element interaction and explicit waiting.
 */
public abstract class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    /**
     * Wait for an element to be clickable and then click it.
     *
     * @param element element to interact with
     */
    protected void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    /**
     * Write text to an input field after waiting for visibility.
     *
     * @param element input element
     * @param text text to write
     */
    protected void type(WebElement element, String text) {
        // Dismiss any intrusive pop‑up that may cover input fields, such as
        // Chrome's password leak warning.  Doing this here ensures the
        // method is robust no matter when the overlay appears.
        utils.PopupHandler.dismissPasswordBreachPopup(driver);
        // Wait until the element is visible and clickable to avoid
        // ElementNotInteractableException.  Some inputs may not be ready
        // immediately after navigation or may be covered by transient overlays.
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Get the text of a visible element.
     *
     * @param element WebElement to extract text from
     * @return trimmed text
     */
    protected String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText().trim();
    }
}