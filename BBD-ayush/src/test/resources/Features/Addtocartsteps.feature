Feature: Add products to cart on SauceDemo

  Scenario: Successfully add a product to the cart
    Given user is on the SauceDemo login page
    When user logs in with valid credentials
    And user adds "Sauce Labs Backpack" to the cart
    Then the cart badge should display "1"
    When user opens the shopping cart
    Then the cart should contain "Sauce Labs Backpack"