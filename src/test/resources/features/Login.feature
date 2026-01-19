Feature: User Authentication
  As a user I want to be able to log in to my account
  So that I can access the app functionality

  Background:
    Given the user is on the products page
    And the user opens the menu

  @login @regression
  Scenario Outline: Successful login with valid credentials
    When the user clicks on login from menu
    Then the login page should be displayed
    When the user enters username "<username>" and password "<password>"
    And the user clicks login button
    Then the user should be logged in successfully

    Examples:
      | username        | password |
      | bob@example.com | 10203040 |