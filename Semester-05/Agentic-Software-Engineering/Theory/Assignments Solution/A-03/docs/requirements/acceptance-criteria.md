# Restaurant System — Acceptance Criteria

## US-01 — Create and update table orders

**Source:** N-03 (Waiter)

### Normal scenario

@US-01.NORMAL

Given Table 5 has no open order  
When the waiter creates an order containing two menu items  
Then one open order is associated with Table 5  
And both items belong to that order

### Negative scenario

@US-01.NEGATIVE

Given Table 5 already has an open order  
When the waiter attempts to create another open order for Table 5  
Then a second open order is not created

### Boundary scenario

@US-01.BOUNDARY

Given Table 5 has exactly one open order  
When the waiter adds one additional menu item  
Then the item is added to the existing order  
And the table still has only one open order

---

## US-02 — Change an item's price on an order

**Source:** N-01 (Manager), N-02 (Waiter)

### Normal scenario

@US-02.NORMAL

Given a regular customer complains about a menu item's price  
And the item belongs to an existing order  
When the waiter requests a price change  
Then the system applies the price-change permission rule confirmed by the manager

**BLOCKED — N-01 and N-02 conflict.**

### Negative scenario

@US-02.NEGATIVE

Given a waiter attempts to change an item's price  
When the requested change is not permitted by the confirmed price-change rule  
Then the item's price remains unchanged

**BLOCKED — Permission rules require confirmation.**

### Boundary scenario

@US-02.BOUNDARY

Given an item has its original menu price  
When a regular customer complains about that price  
And the waiter requests an order-specific price change  
Then the system applies the confirmed exception rule without changing the menu price

**BLOCKED — Order-specific price overrides are not reconciled with N-01.**

---

## US-03 — Prevent cancellation after preparation starts

**Source:** N-05 (Waiter)

### Normal scenario

@US-03.NORMAL

Given an ordered item has entered the Preparing status  
When cancellation of that item is requested  
Then the item remains in the order

### Negative scenario

@US-03.NEGATIVE

Given an ordered item has entered the Ready status  
When cancellation of that item is requested  
Then the item remains in the order

### Boundary scenario

@US-03.BOUNDARY

Given an ordered item is waiting to be prepared  
When kitchen preparation starts and the item enters Preparing  
Then cancellation of that item is no longer permitted

**Note:** The interaction with the cashier's order-level cancellation authority in N-06 requires confirmation.

---

## US-04 — Track kitchen preparation progress

**Source:** N-04 (Kitchen Staff)

### Normal scenario

@US-04.NORMAL

Given an ordered item is waiting to be cooked  
When kitchen staff marks it Preparing and then Ready  
Then the item's status changes to Preparing and then Ready  
And the waiter is informed that the item is Ready

### Negative scenario

@US-04.NEGATIVE

Given an ordered item is waiting to be cooked  
When kitchen staff attempts to mark it Ready without first marking it Preparing  
Then the item does not bypass the stated preparation sequence

### Boundary scenario

@US-04.BOUNDARY

Given an ordered item has reached Preparing  
When kitchen staff marks it Ready  
Then the item reaches the Ready status  
And the waiter is informed that it is ready

---

## US-05 — Cancel and refund an order

**Source:** N-05 (Waiter), N-06 (Cashier)

### Normal scenario

@US-05.NORMAL

Given a customer is unhappy with an order  
When the cashier cancels the order and requests a refund  
Then the order is cancelled  
And the refund is processed

### Negative scenario

@US-05.NEGATIVE

Given an order contains an item that the kitchen has started preparing  
When the cashier requests cancellation of the entire order  
Then the system follows the confirmed relationship between the item-level cancellation restriction and order-level cancellation authority

**BLOCKED — N-05 and N-06 conflict.**

### Boundary scenario

@US-05.BOUNDARY

Given a customer is unhappy with an order containing items at different preparation stages  
When the cashier requests cancellation and a refund  
Then the system follows the confirmed cancellation and refund rules for each affected item

**BLOCKED — Treatment of items at different preparation stages is unspecified.**

---

## US-06 — Calculate the customer bill

**Source:** N-07 (Cashier)

### Normal scenario

@US-06.NORMAL

Given an order has an item total of Rs. 1,000  
When the cashier calculates the bill  
Then the service charge is Rs. 100  
And the bill total is Rs. 1,100

### Negative scenario

@US-06.NEGATIVE

Given an order has an item total of Rs. 4,999  
When the cashier calculates the bill  
Then the system does not apply the discount reserved for orders above Rs. 5,000  
And the 10% service charge is included

### Boundary scenario

@US-06.BOUNDARY

Given an order has an item total of Rs. 5,000  
When the cashier calculates the bill  
Then the system applies the confirmed discount eligibility rule

**BLOCKED — The exact threshold interpretation, discount amount and calculation order require confirmation.**

---

## US-07 — Accept payment and print a receipt

**Source:** N-08 (Cashier)

### Normal scenario

@US-07.NORMAL

Given a customer has an outstanding bill  
When the cashier receives payment in cash  
Then the payment is accepted  
And a receipt is printed after payment

### Negative scenario

@US-07.NEGATIVE

Given a customer's bill has not been paid  
When receipt printing is requested  
Then a receipt is not treated as a receipt issued after payment

### Boundary scenario

@US-07.BOUNDARY

Given a customer has an outstanding bill  
When the cashier receives payment by card  
Then the payment is accepted  
And a receipt is printed after payment

---

## US-08 — Maintain the restaurant menu

**Source:** N-01 (Manager)

### Normal scenario

@US-08.NORMAL

Given the manager wants to introduce a new menu item  
When the manager adds the item  
Then the menu contains the newly added item

### Negative scenario

@US-08.NEGATIVE

Given a waiter is logged into the system  
When the waiter attempts to add, edit or remove a menu item  
Then the waiter is not permitted to perform that operation

### Boundary scenario

@US-08.BOUNDARY

Given a menu item already exists  
When the manager changes its price  
Then the menu item has the updated price

---

## US-09 — Identify low-stock ingredients

**Source:** N-09 (Manager)

### Normal scenario

@US-09.NORMAL

Given an ingredient has been identified as running low  
When the manager checks the ingredient stock  
Then the manager is informed that the ingredient is running low

### Negative scenario

@US-09.NEGATIVE

Given an ingredient has not been identified as running low  
When the manager checks its stock  
Then the system does not classify it as running low without meeting the confirmed low-stock condition

### Boundary scenario

@US-09.BOUNDARY

Given an ingredient's available quantity reaches its confirmed low-stock threshold  
When the stock condition is evaluated  
Then the ingredient is identified as running low

**BLOCKED — The threshold and ingredient consumption rules have not been defined.**

---

## US-10 — Generate the daily sales report

**Source:** N-10 (Manager)

### Normal scenario

@US-10.NORMAL

Given the restaurant has completed its business day  
When the manager requests the closing sales report  
Then the day's sales report is produced  
And it includes the five best-selling items

### Negative scenario

@US-10.NEGATIVE

Given the business day has not reached closing time  
When the manager requests the closing sales report  
Then the system follows the confirmed report-generation timing rule

**BLOCKED — N-10 does not specify whether reports can be generated before closing.**

### Boundary scenario

@US-10.BOUNDARY

Given exactly five distinct menu items have sales during the business day  
When the closing sales report is generated  
Then all five items are included in the report

**BLOCKED — The definition of best-selling and the ranking metric require confirmation.**