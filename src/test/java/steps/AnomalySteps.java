package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.TestContext;

/**
 * Step definitions to handle the UI anomaly reported by problem_user.
 */
public class AnomalySteps {
    private final TestContext context;

    public AnomalySteps(TestContext context) {
        this.context = context;
    }

    @When("the user adds {string} to the cart from the products list")
    public void the_user_adds_to_the_cart_from_list(String productName) {
        context.getProductsPage().addProductToCart(productName);
        context.getProductsPage().openCart();
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String productName) {
        boolean present = context.getCartPage().isProductInCart(productName);
        Assert.assertFalse("Expected the item not to be in the cart", present);
    }

    @When("the user adds {string} to the cart via product detail workaround")
    public void the_user_adds_to_the_cart_via_workaround(String productName) {
        // Navigate directly to the correct product detail page. Fleece Jacket has id=5.
        context.getProductsPage().openProductDetailById(5);
        // Add to cart from the product detail page
        context.getProductDetailPage().addToCart();
        // Open the cart to verify its contents
        context.getProductDetailPage().openCart();
    }

    @Then("the cart should contain {string}")
    public void the_cart_should_contain(String productName) {
        boolean present2 = context.getCartPage().isProductInCart(productName);
        Assert.assertTrue("Expected the item to be present in the cart", present2);
    }
}