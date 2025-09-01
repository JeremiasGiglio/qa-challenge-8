package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverFactory;
import utils.TestContext;

/**
 * Cucumber hooks to initialise and close the WebDriver before and after each scenario.
 * Uses dependency injection to share the TestContext across step definitions.
 */
public class Hooks {
    private final TestContext testContext;

    public Hooks(TestContext context) {
        this.testContext = context;
    }

    @Before
    public void setUp() {
        DriverFactory factory = new DriverFactory();
        testContext.setDriver(factory.initializeDriver());
        // Instantiate page objects after driver creation
        testContext.setLoginPage(new pages.LoginPage(testContext.getDriver()));
        testContext.setProductsPage(new pages.ProductsPage(testContext.getDriver()));
        testContext.setProductDetailPage(new pages.ProductDetailPage(testContext.getDriver()));
        testContext.setCartPage(new pages.CartPage(testContext.getDriver()));
        testContext.setCheckoutInformationPage(new pages.CheckoutInformationPage(testContext.getDriver()));
        testContext.setCheckoutOverviewPage(new pages.CheckoutOverviewPage(testContext.getDriver()));
        testContext.setCheckoutCompletePage(new pages.CheckoutCompletePage(testContext.getDriver()));
        testContext.resetTotals();
    }

    @After
    public void tearDown() {
        if (testContext.getDriver() != null) {
            testContext.getDriver().quit();
        }
    }
}