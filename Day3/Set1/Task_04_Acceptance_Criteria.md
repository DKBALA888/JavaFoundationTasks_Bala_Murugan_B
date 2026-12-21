# Task 04 — Acceptance Criteria

These stories and estimates describe the proposed grocery delivery application for the academic assignment.

The following five stories use the Given / When / Then format. US05 includes an additional negative scenario.

### US01 — Browse products

```gherkin
Scenario: Browse groceries by category
Given the customer is on the grocery homepage
And the catalogue contains products organised by category
When the customer selects a product category
Then the system displays products belonging to that category
```

### US02 — Search products

```gherkin
Scenario: Search for groceries by name
Given the customer is on the product search page
And the catalogue contains products with "Rice" in their names
When the customer searches for "Rice"
Then the system displays products whose names match "Rice"
```

### US05 — Add products to cart

```gherkin
Scenario: Add an available product to the cart
Given a product is available in stock
When the customer selects Add to Cart
Then the product is added to the cart
And the cart total is updated

Scenario: Prevent adding an out-of-stock product
Given a product is out of stock
When the customer attempts to add the product to the cart
Then the system displays an out-of-stock message
And the product is not added to the cart
And the cart total remains unchanged
```

### US08 — Place an order

```gherkin
Scenario: Place a cash-on-delivery order
Given the cart contains available products
And a valid delivery address has been entered
When the customer confirms the cash-on-delivery order
Then the system creates an order
And generates a unique order ID
```

### US10 — View order status

```gherkin
Scenario: View the latest order status
Given the customer has placed an order
When the customer opens the tracking page for that order
Then the system displays the latest recorded order status
```

See [Task 02 — Epics and User Stories](Task_02_Epics_and_User_Stories.md) for the full user story descriptions.
