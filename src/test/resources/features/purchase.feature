Feature: Successful transaction validation

  As a standard user
  I want to complete a purchase successfully
  So that I can ensure the checkout flow works correctly

  Scenario: Standard user completes a purchase and verifies pricing
    Given the user logs in with username "standard_user" and password "secret_sauce"
    When the user adds the following products to the cart:
      | productName             |
      | Sauce Labs Backpack     |
      | Sauce Labs Bolt T-Shirt |
    And the user proceeds to checkout
    And the user enters checkout information:
      | firstName | lastName | postalCode |
      | John      | Doe      | 90210      |
    Then the item total on the overview page matches the sum of selected products
    And the final total equals the item total plus tax
    And the user completes the purchase
    And the user should see a confirmation message