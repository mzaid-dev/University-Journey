# Restaurant System — User Stories

| ID | Story | Source | Priority | Status |
|---|---|---|---|---|
| US-01 | As a waiter, I want to create an order for a table and add further items to its existing open order, so that I can manage the customer's requests in one order. | N-03 (Waiter) | High | Draft |
| US-02 | As a waiter, I want to adjust an item's price on an order when a regular customer complains, so that I can respond to the customer's price concern. | N-02 (Waiter) | Medium | Draft |
| US-03 | As a waiter, I want an item to become non-cancellable once kitchen preparation has started, so that preparation already underway is not cancelled. | N-05 (Waiter) | Medium | Draft |
| US-04 | As kitchen staff, I want to track each ordered item's progress from waiting to Preparing and then Ready, so that I can manage the preparation of customer orders. | N-04 (Kitchen Staff) | High | Draft |
| US-05 | As a cashier, I want to cancel and refund an order when a customer is unhappy, so that I can respond to the customer's dissatisfaction. | N-06 (Cashier) | Medium | Draft |
| US-06 | As a cashier, I want to calculate the bill using the item total, 10% service charge and applicable discount, so that customers are charged according to the restaurant's billing rules. | N-07 (Cashier) | High | Draft |
| US-07 | As a cashier, I want to accept cash or card payments and print a receipt after payment, so that customers receive confirmation of their payment. | N-08 (Cashier) | High | Draft |
| US-08 | As a manager, I want to add, edit and remove menu items and change their prices, so that I can maintain the restaurant's menu. | N-01 (Manager) | High | Draft |
| US-09 | As a manager, I want to identify ingredients that are running low, so that I can reorder them in time. | N-09 (Manager) | Medium | Draft |
| US-10 | As a manager, I want to receive the day's sales report at closing time, including the five best-selling items, so that I can review the restaurant's daily sales. | N-10 (Manager) | Medium | Draft |

## Assumptions

1. Priorities are initial estimates and should be confirmed with the restaurant stakeholders.
2. N-01 and N-02 describe conflicting price-changing permissions. US-02 and US-08 are retained separately until the manager confirms the final rule.
3. N-05 and N-06 describe potentially conflicting cancellation rules. Both stories are retained until the cancellation and refund rules are clarified.
4. The discount mentioned in N-07 is applicable to orders above Rs. 5,000, but its amount and calculation method remain undecided.
5. The waiter notification requirement in N-04 is retained as a requirement, but its notification method is not assumed.

## Notes not covered

1. **N-11 (Manager role not specified):** Advance bookings must be honoured, but the notes do not identify which staff role manages bookings. No role-specific user story has been invented.
2. **N-12 (System-wide requirement):** The application must run on the counter PC without internet, and staff must log in using individual accounts. These are system-level requirements rather than role-specific user stories.
3. **N-04:** The waiter must be informed when an item becomes Ready. This is included in the kitchen workflow, but the notification method remains unspecified.
4. **N-09:** Low-stock thresholds and ingredient consumption quantities are not specified.
5. **N-10:** The definition of best-selling and the sales-report calculation rules are not specified.
6. **Restaurant context:** The system must use CSV/Excel files for data storage. Online delivery and staff salaries are outside the project scope.