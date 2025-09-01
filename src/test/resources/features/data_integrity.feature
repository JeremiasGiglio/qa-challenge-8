Feature: Data integrity of cart totals

  Scenario: Verify item total equals sum of product prices
    Given the user logs in with username "standard_user" and password "secret_sauce"
    When the user adds the following products to the cart:
      | productName           |
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
      | Sauce Labs Onesie     |
    And the user proceeds directly to the overview page
    Then the item total on the overview page matches the sum of selected products