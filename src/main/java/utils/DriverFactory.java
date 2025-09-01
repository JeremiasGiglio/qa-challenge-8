package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Factory class responsible for creating and configuring a WebDriver instance.
 * Uses WebDriverManager to automatically download the required browser driver.
 */
public class DriverFactory {
    private WebDriver driver;

    /**
     * Initialise a Chrome WebDriver with sensible defaults.
     *
     * @return a configured WebDriver instance
     */
    public WebDriver initializeDriver() {
        // Setup the ChromeDriver binary via WebDriverManager
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        // Uncomment the next line to run in headless mode
        // options.addArguments("--headless=new");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");
        // Disable Chrome password manager and password leak detection prompts.
        // These pop‑ups can interfere with automation flows when logging in with
        // known credentials. See discussion about disabling the "Change your
        // password" alert in Chrome.
        java.util.Map<String, Object> prefs = new java.util.HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        // Disables Safe Browsing password leak detection.
        prefs.put("safebrowsing.enabled", false);
        // Disable password leak detection (unsafe password warning) for Chrome versions >=122.
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        // Explicitly disable features that trigger password warnings.
        options.addArguments("--disable-features=PasswordLeakDetection,PasswordManagerEnabled,SavePasswordBubble");
        // Run in incognito mode to avoid using any stored credentials or password manager state.
        options.addArguments("--incognito");
        driver = new ChromeDriver(options);
        // Set an implicit wait to handle simple synchronisation
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    /**
     * Returns the current WebDriver instance.
     *
     * @return the active WebDriver
     */
    public WebDriver getDriver() {
        return driver;
    }
}