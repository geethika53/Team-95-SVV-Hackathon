Feature: Manual Performance Testing of Food Delivery App

  Scenario: Page load performance
    Given the food delivery application is opened
    Then the home page should load successfully

  Scenario: Add to cart performance
    When the user clicks on Add to Cart
    Then the item should be added to the cart

  Scenario: Rapid add to cart performance
    When the user clicks Add to Cart multiple times
    Then the application should remain responsive

  Scenario: Search functionality performance
    When the user searches for a food item
    Then matching food items should be displayed