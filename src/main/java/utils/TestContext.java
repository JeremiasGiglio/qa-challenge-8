package utils;

import org.openqa.selenium.WebDriver;
import pages.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Holder for shared state during a test scenario. This allows step definitions
 * to access page objects and computed values without resorting to static
 * variables or global state.
 */
// This class will be instantiated once per scenario by the dependency
// injection container (PicoContainer). No annotation is needed for
// scenario-scoped objects when using cucumber-picocontainer.
public class TestContext {
    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;
    private CheckoutInformationPage checkoutInformationPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;

    // List of added products and running total for dynamic assertions
    private final List<String> addedProducts = new ArrayList<>();
    private double expectedItemTotal;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public LoginPage getLoginPage() {
        return loginPage;
    }

    public void setLoginPage(LoginPage loginPage) {
        this.loginPage = loginPage;
    }

    public ProductsPage getProductsPage() {
        return productsPage;
    }

    public void setProductsPage(ProductsPage productsPage) {
        this.productsPage = productsPage;
    }

    public ProductDetailPage getProductDetailPage() {
        return productDetailPage;
    }

    public void setProductDetailPage(ProductDetailPage productDetailPage) {
        this.productDetailPage = productDetailPage;
    }

    public CartPage getCartPage() {
        return cartPage;
    }

    public void setCartPage(CartPage cartPage) {
        this.cartPage = cartPage;
    }

    public CheckoutInformationPage getCheckoutInformationPage() {
        return checkoutInformationPage;
    }

    public void setCheckoutInformationPage(CheckoutInformationPage checkoutInformationPage) {
        this.checkoutInformationPage = checkoutInformationPage;
    }

    public CheckoutOverviewPage getCheckoutOverviewPage() {
        return checkoutOverviewPage;
    }

    public void setCheckoutOverviewPage(CheckoutOverviewPage checkoutOverviewPage) {
        this.checkoutOverviewPage = checkoutOverviewPage;
    }

    public CheckoutCompletePage getCheckoutCompletePage() {
        return checkoutCompletePage;
    }

    public void setCheckoutCompletePage(CheckoutCompletePage checkoutCompletePage) {
        this.checkoutCompletePage = checkoutCompletePage;
    }

    public List<String> getAddedProducts() {
        return addedProducts;
    }

    public void addProduct(String name) {
        this.addedProducts.add(name);
    }

    public double getExpectedItemTotal() {
        return expectedItemTotal;
    }

    public void addToExpectedItemTotal(double price) {
        this.expectedItemTotal += price;
    }

    public void resetTotals() {
        this.expectedItemTotal = 0;
        this.addedProducts.clear();
    }
}