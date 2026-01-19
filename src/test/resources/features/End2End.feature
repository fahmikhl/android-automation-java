Feature: Guest Checkout with Login Required
  As a guest, I can choose products and I should login before checkout,
  so that I can continue to make purchase

  Background:
    Given the user is on the products page

  @e2e @regression
  Scenario Outline: Guest tries to checkout and should login first to proceed the purchase
    When the user clicks on the "<product>" product
    And the product details page should be displayed
    And the user adds the product to cart
    Then the product should be added to cart successfully
    When the user opens the cart
    And the cart page should be displayed
    And the user proceeds to checkout
    Then the login page should be displayed
    When the user enters username "<username>" and password "<password>"
    And the user clicks login button
    Then the checkout page should be displayed
    When the user fills shipping information with "<fullName>", "<address>", "<city>", "<zipCode>", "<country>"
    And the user proceeds to payment
    And the user fills payment information using data set <payment>
    And the user reviews the order
    And the user places the order
    Then the order should be completed successfully

    Examples:
      | product  |  | username        | password | fullName         | address     | city    | zipCode | country |  | payment |
      | backpack |  | bob@example.com | 10203040 | Satoshi Nakamoto | Jakarta 168 | Jakarta | 69420   | ID      |  | 1       |
      | backpack |  | bob@example.com | 10203040 | Vitalik Buterin  | Lembang 168 | Bandung | 69420   | ID      |  | 2       |