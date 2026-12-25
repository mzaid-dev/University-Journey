# Assignment Statement

A Family Restaurant in Lahore wants a Java 25 console application to run the restaurant. As its requirements analyst and software designer, turn the information below into requirements (user stories and acceptance criteria) and a design (use case diagram, class diagram, and development architecture). You are not required to generate Java code.

## About the restaurant and the system

- The restaurant has 20 tables and serves on average 150 orders a day. Orders exceed this on special occasions like Eid.
- The system users are the Waiter, Kitchen Staff, Cashier and Manager. Customers do not use the system.
- Each menu item has a name, a category (Starter, Main, Dessert or Drink), a price in Rs. and an availability flag.
- A waiter takes an order for a table; the kitchen prepares it item by item; it is then served and billed by the cashier.
- Ingredients are kept in stock and counted in kilograms or pieces.
- Data is stored in CSV/Excel files.
- Online delivery and staff salaries are out of scope.

## Interview notes

The notes were collected from different people on different days. They may disagree, leave things out, or use unclear words. The description above and these notes are your only sources of requirements: do not add unsupported features. Save the notes as docs/requirements/notes.md.

| ID | Role | Interview note |
|----|------|----------------|
| N-01 | Manager | Only the manager adds, edits, or removes menu items and changes prices. |
| N-02 | Waiter | When a regular customer complains about a price, I should be able to change that item's price on the order. |
| N-03 | Waiter | I take the order at the table. One table has one open order at a time; more items are added to the same order. |
| N-04 | Kitchen Staff | I see the items waiting to be cooked and mark each one Preparing, then Ready. The waiter must be told when an item is ready. |
| N-05 | Waiter | Once the kitchen starts preparing an item, it cannot be cancelled. |
| N-06 | Cashier | I can cancel and refund any order at any time if the customer is unhappy. |
| N-07 | Cashier | The bill is the item total plus the 10% service charge. Orders above Rs. 5,000 get a discount. |
| N-08 | Cashier | Payment is by cash or card. I print a receipt after payment. |
| N-09 | Manager | I want to know when an ingredient is running low, so I can reorder in time. |
| N-10 | Manager | At closing time, I want the day's sales report, with the five best-selling items. |
| N-11 | Manager | Customers who book ahead must get their table. |
| N-12 | Owner | Everything must run on the counter PC without internet. Staff log in with their own account. |