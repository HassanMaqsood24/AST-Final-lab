Feature: Shopping Cart Management and Checkout
  As an online shopper
  I want to add and remove catalogue items, apply valid discount codes, and see accurate shipping and totals
  So that I can review my order before checkout

  Background:
    Given the customer has an empty cart

  Rule: Managing items in the cart

    @smoke
    Scenario: Add one item to the cart
      When the customer adds 1 "Pen" to the cart
      Then the cart should contain 1 of "Pen"
      And the subtotal should be $2.00
      And the shipping cost should be $5.00
      And the cart total should be $7.00

    @smoke
    Scenario: Add the same item twice increases its quantity
      When the customer adds 2 "Notebook" to the cart
      And the customer adds 3 "Notebook" to the cart
      Then the cart should contain 5 of "Notebook"
      And the subtotal should be $25.00

    @smoke
    Scenario: Remove an item from the cart
      When the customer adds 1 "Backpack" to the cart
      And the customer adds 2 "Pen" to the cart
      And the customer removes "Backpack" from the cart
      Then the cart should contain 2 of "Pen"
      But the cart should not contain "Backpack"
      And the subtotal should be $4.00

    @smoke
    Scenario: Empty cart total is $0
      Then the cart should be empty
      And the subtotal should be $0.00
      And the shipping cost should be $0.00
      And the numeric total should be 0.0

    @regression
    Scenario: Calculate subtotal of mixed items using a DataTable
      When the customer adds these items
        | item       | quantity |
        | Pen        | 2        |
        | Notebook   | 3        |
        | Backpack   | 1        |
      Then the cart should contain 2 of "Pen"
      And the cart should contain 3 of "Notebook"
      And the cart should contain 1 of "Backpack"
      And the subtotal should be $59.00
      And the shipping cost should be $0.00
      And the cart total should be $59.00

  Rule: Shipping threshold rules

    @regression
    Scenario: Shipping is charged when discounted subtotal is under $50
      When the customer adds 1 "Backpack" to the cart
      Then the subtotal should be $40.00
      And the shipping cost should be $5.00
      And the cart total should be $45.00

    @regression
    Scenario: Shipping is free when discounted subtotal is $50 or more
      When the customer adds 1 "Headphones" to the cart
      Then the subtotal should be $60.00
      And the shipping cost should be $0.00
      And the cart total should be $60.00

  Rule: Negative scenarios and validation errors

    @negative
    Scenario: Adding quantity 0 is refused
      When the customer adds 0 "Pen" to the cart
      Then an error message "Quantity must be at least 1" should be shown
      But the cart should be empty

    @negative
    Scenario: Adding an eleventh unit of the same item is refused
      When the customer adds 10 "Pen" to the cart
      And the customer adds 1 "Pen" to the cart
      Then an error message "Cannot have more than 10 of Pen in the cart" should be shown
      And the cart should contain 10 of "Pen"

    @negative
    Scenario: Removed item must not appear in the cart
      When the customer adds 1 "Headphones" to the cart
      And the customer removes "Headphones" from the cart
      Then the cart should not contain "Headphones"
      And the cart should be empty

    @negative
    Scenario: Applying an invalid discount code is refused
      When the customer adds 1 "Headphones" to the cart
      And the customer applies discount code "BOGUS50"
      Then an error message "Invalid code" should be shown

  Rule: Discount codes and shipping boundary matrix

    @regression
    Scenario Outline: Evaluate discount codes and the $50 shipping boundary
      When the customer adds items worth <subtotal> using <hp> Headphones, <bp> Backpack, <nb> Notebook, and <pen> Pen
      And the customer applies discount code "<code>"
      Then the checkout outcome should be total <total> and error "<error>"

      Examples:
        | case                            | subtotal | hp | bp | nb | pen | code    | total  | error        |
        | SAVE10 on $40 (shipping $5)     | 40.0     | 0  | 1  | 0  | 0   | SAVE10  | $41.00 | NONE         |
        | SAVE10 on $60 (free shipping)   | 60.0     | 1  | 0  | 0  | 0   | SAVE10  | $54.00 | NONE         |
        | SAVE20 at $99 (not eligible)    | 99.0     | 1  | 0  | 7  | 2   | SAVE20  | $99.00 | NONE         |
        | SAVE20 at $100 (20% off)        | 100.0    | 1  | 1  | 0  | 0   | SAVE20  | $80.00 | NONE         |
        | Invalid discount code           | 60.0     | 1  | 0  | 0  | 0   | INVALID | $0.00  | Invalid code |
        | Shipping boundary at $49 ($5)   | 49.0     | 0  | 1  | 1  | 2   | NONE    | $54.00 | NONE         |
        | Shipping boundary at $50 (free) | 50.0     | 0  | 1  | 2  | 0   | NONE    | $50.00 | NONE         |
