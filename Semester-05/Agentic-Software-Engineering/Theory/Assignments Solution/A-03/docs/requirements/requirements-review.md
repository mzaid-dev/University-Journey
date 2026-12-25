# Requirements Review

## Review summary

The review found two unresolved major conflicts:

1. **F-01 — Price permissions:** N-01 gives price-changing authority to the manager, whereas N-02 requests waiter price overrides.
2. **F-02 — Cancellation:** N-05 prohibits cancellation after preparation starts, whereas N-06 allows the cashier to cancel and refund any order.

Neither conflict is resolved in the supplied files.

## Main findings

| Item | Check made | Result | Fix |
|---|---|---|---|
| US-01 | One open order per table; additional items join it. | Correct | Keep. |
| US-01 | Order-closing rules are defined. | Unclear | Confirm when an order becomes closed (F-13). |
| US-02 | Waiter can change item prices. | Wrong role | Resolve N-01/N-02. Until confirmed, follow the provisional manager-only rule. |
| AC-02 | Price-change permission is testable. | Unclear | Replace the blocked criteria after stakeholder confirmation. |
| AC-02 Boundary | Order-specific price override is permitted. | Invented | Remove unless explicitly approved. |
| US-03 | Items cannot be cancelled after preparation starts. | Correct | Keep. |
| AC-03 | Ready items cannot be cancelled. | Correct | Keep the item-level restriction. |
| US-03/US-05 | Item and order cancellation rules agree. | Unclear | Resolve N-05/N-06 and define mixed preparation-stage behaviour (F-02). |
| US-04 | Kitchen staff updates items from Preparing to Ready. | Correct | Keep. |
| AC-04 | Ready notification is sent to waiter. | Correct | Keep the outcome; leave notification method open (F-08). |
| AC-04 | Kitchen staff can see waiting items. | Missing | Add an explicit criterion for viewing waiting items (N-04). |
| US-05 | Cashier can cancel and refund an order. | Correct | Keep the cashier role. |
| AC-05 | Refund is processed. | Unclear | Clarify refund handling and interaction with item preparation restrictions. |
| US-06 | Service charge is 10%. | Correct | Keep. |
| AC-06 Normal | Rs. 1,000 item total produces Rs. 100 service charge and Rs. 1,100 bill. | Correct | Keep the calculation. |
| AC-06 Negative | Rs. 4,999 does not qualify for discount. | Correct | Keep, subject to confirmation of the threshold basis. |
| AC-06 Boundary | Rs. 5,000 discount eligibility. | Unclear | The literal wording “above Rs. 5,000” excludes exactly Rs. 5,000. Confirm if stakeholders intended otherwise. |
| US-06 | Discount amount and calculation order. | Missing | Obtain discount rate/amount and calculation sequence (F-03/F-04). |
| US-07 | Cash and card payments are accepted. | Correct | Keep. |
| AC-07 | Receipt printed after payment. | Correct | Keep. |
| US-07 | Payment recording and receipt contents. | Missing | Obtain payment-recording and receipt-content requirements (F-10). |
| US-08 | Manager maintains menu and prices. | Correct | Keep. |
| AC-08 | Waiter cannot maintain menu items. | Correct | Keep. |
| US-08 | Menu item attributes and categories. | Missing | Add name, category, price in Rs. and availability flag. |
| US-09 | Manager identifies low-stock ingredients. | Correct | Keep. |
| AC-09 | Low-stock threshold is defined. | Unclear | Obtain thresholds for ingredients (F-07). |
| US-09 | Ingredient consumption quantities are defined. | Missing | Define stock reduction and ingredient usage. |
| US-10 | Manager receives closing sales report with five best-selling items. | Correct | Keep. |
| AC-10 Negative | Early report requests are restricted. | Invented | Remove the unsupported restriction. N-10 only specifies a report at closing. |
| AC-10 Boundary | Exactly five sold items appear in report. | Correct | Keep, without assuming a ranking formula. |
| US-10 | Best-selling calculation and tie handling. | Unclear | Confirm ranking metric and tie rules (F-09). |
| N-11 | Advance bookings are represented. | Missing | Add a booking requirement without inventing the responsible role or workflow. |
| N-12 | Offline operation and individual accounts are represented. | Missing | Add system-level requirements for counter-PC offline operation and individual staff logins. |
| Context | CSV/Excel storage is represented. | Missing | Record as a mandatory storage constraint. |
| Context | Ingredients use kilograms or pieces. | Missing | Add the specified stock units. |
| Context | Serving hand-off is represented. | Missing | Clarify whether serving must be recorded by the system. |
| Context | 20 tables and approximately 150 daily orders are considered. | Missing | Use as design context and obtain measurable capacity targets. |
| Scope | Online delivery and salaries remain excluded. | Correct | Keep out of scope. |
| Roles | Four staff roles are represented. | Correct | Keep Waiter, Kitchen Staff, Cashier and Manager. Customers are not system users. |
| A1 | Every A1 conflict is resolved. | Unclear | No A1 identifier exists in the supplied sources. F-01 and F-02 remain unresolved. |

## Numerical verification

- Service charge: 10%.
- Rs. 1,000 item total: Rs. 100 service charge; Rs. 1,100 total before discount.
- Discount threshold: Above Rs. 5,000.
- Exactly Rs. 5,000: Not eligible under the literal wording.
- Discount rate: Not provided.
- Discount calculation order: Not provided.
- Restaurant capacity: 20 tables.
- Average orders: 150 daily, with higher volume on Eid.
- Ingredient units: Kilograms or pieces.

## Role verification

| Role | Supported permissions |
|---|---|
| Waiter | Take table orders and add items to existing open orders. |
| Kitchen Staff | View waiting items and update preparation status. |
| Cashier | Handle order cancellation/refund requests, billing, payment and receipts. |
| Manager | Maintain menu and prices, monitor low stock and review closing sales reports. |
| Customer | Does not use the system. |
| Booking manager | Not specified by the source. |

## Remaining inconsistent or incomplete stories

1. US-02 and AC-02: Price-changing permissions conflict.
2. US-03 and US-05: Item cancellation and order cancellation rules conflict.
3. AC-06: Discount boundary and calculation remain incomplete.
4. US-09 and AC-09: Stock thresholds and consumption rules remain undefined.
5. US-10 and AC-10: Best-selling metric and early-report behaviour need clarification.
6. US-01 and AC-01: Order-closing behaviour is undefined.
7. US-04 and AC-04: Waiting-item visibility needs an explicit criterion.
8. US-07 and AC-07: Receipt contents and payment recording are unspecified.
9. N-11: Booking requirements are missing.
10. N-12: Offline operation and individual staff accounts are missing.

## Readiness decision

**Ready for design: no.**

The requirements are not yet a complete, consistent and testable baseline. The price and cancellation conflicts remain unresolved. Discount calculations, low-stock thresholds and sales-report ranking need clarification. Advance bookings, individual staff accounts, offline operation and CSV/Excel storage also need to be represented.

The A1 conflict cannot be verified because no A1 identifier appears in the supplied documents.