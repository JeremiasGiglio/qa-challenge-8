package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Represents the first step of the checkout process where the user
 * enters personal information.
 */
public class CheckoutInformationPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Fill in the checkout form with the provided personal information and
     * proceed to the next step.
     */
    public void fillInformation(String firstName, String lastName, String postalCode) {
        // Dismiss any browser password warning that may be overlaying the form.
        utils.PopupHandler.dismissPasswordBreachPopup(driver);
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(postalCodeInput, postalCode);
        click(continueButton);
    }
}