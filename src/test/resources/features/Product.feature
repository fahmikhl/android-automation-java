
Feature: Product Details
  As a user, I want to browse products
  So that i can see my number in cart icon

  Background:
    Given the user is on the products page

  @product @regression
  Scenario: View product details
    When the user clicks on the "backpack" product
    And the product details page should be displayed
    And the user adds the product to cart
    Then the product should be added to cart successfully