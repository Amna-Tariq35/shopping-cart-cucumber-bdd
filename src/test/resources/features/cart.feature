
Feature: Shopping Cart Management
  As a customer
  I want to manage items in my shopping cart
  So that I can calculate my order total

  Background:
    Given the cart is empty

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"

  @smoke
  Scenario: Add the same item twice
    When the customer adds 1 "Pen" to the cart
    And the customer adds 2 "Pen" to the cart
    Then the cart should contain 3 "Pen"

  @regression @negative
  Scenario: Remove an item from the cart
    Given the cart contains 2 "Notebook"
    When the customer removes "Notebook" from the cart
    Then the cart should not contain "Notebook"

  @regression
  Scenario: Empty cart total
    When the customer checks the cart total
    Then the cart total should be $0.00

  @regression
  Scenario: Calculate mixed items subtotal
    When the customer adds 2 "Pen" to the cart
    And the customer adds 1 "Notebook" to the cart
    Then the cart subtotal should be $9.00

  Rule: Shipping charges depend on the discounted subtotal

    @regression
    Scenario: Charge shipping for subtotal below $50
      When the customer adds 1 "Backpack" to the cart
      Then the shipping cost should be $5.00

    @regression
    Scenario: Free shipping for subtotal of $50 or more
      When the customer adds 1 "Backpack" to the cart
      And the customer adds 2 "Headphones" to the cart
      Then the cart subtotal should be $160.00
      And the shipping cost should be $0.00

  @negative
  Scenario: Refuse to add an item with zero quantity
    When the customer adds 0 "Pen" to the cart
    Then the cart should reject the request with message "Quantity must be at least 1"

  @negative
  Scenario: Refuse to add more than 10 units of an item
    Given the cart contains 10 "Pen"
    When the customer adds 1 "Pen" to the cart
    Then the cart should reject the request with message "Maximum quantity is 10"

  @regression
  Scenario: Add multiple items using a data table
    When the customer adds these items
      | item     | quantity |
      | Pen      | 2        |
      | Notebook | 1        |
    Then the cart subtotal should be $9.00

  @regression
  Scenario Outline: Apply discount codes and calculate shipping
    Given the cart has a subtotal of <subtotal>
    When the customer applies discount code "<code>"
    Then the discounted subtotal should be <discountedSubtotal>
    And the shipping cost should be <shipping>
    And the discount error should be "<error>"

    Examples:
      | subtotal | code   | discountedSubtotal | shipping | error        |
      | $50.00   | SAVE10 | $45.00              | $5.00    |              |
      | $100.00  | SAVE10 | $90.00              | $0.00    |              |
      | $99.00   | SAVE20 | $99.00              | $0.00    |              |
      | $100.00  | SAVE20 | $80.00              | $0.00    |              |
      | $50.00   | WRONG  | $50.00              | $0.00    | Invalid code |
      | $49.00   | SAVE10 | $44.10              | $5.00    |              |
      | $50.00   | SAVE10 | $45.00              | $5.00    |              |
