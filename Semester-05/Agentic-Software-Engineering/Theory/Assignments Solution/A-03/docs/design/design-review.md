# Restaurant Management System — Design Review

## 1. Review scope and evidence

This review compares the supplied `usecase-diagram.md`, `class-diagram.md` and `architecture-final.md` against the approved `user-stories.md` and `acceptance-criteria.md`.

The supplied user-story file contains US-01 through US-10 only. It explicitly records N-11 (advance bookings) and N-12 (offline operation and individual staff accounts) as requirements without role-specific user stories. The design documents' references to US-11 and US-12 therefore do not correspond to IDs in the approved user-story file.

### Defect classifications

- **Gap** — a requirement is absent, or the design omits something needed to satisfy it.
- **Mismatch** — the design contradicts, misstates, misattributes or over-specifies a requirement.
- **Invented** — the design asserts a role, rule, attribute, relationship or behaviour that the supplied requirements do not establish.

A relationship marked **Not established** is not automatically a defect: it means the requirements do not provide enough evidence to approve its exact multiplicity or semantics. Where the design presents it as fact, it is recorded as an invented or unsupported design detail.

## 2. Findings table

| Defect | Requirement quote | Element | Type | Fix |
|---|---|---|---|---|
| UC-04 is traced to US-03, but US-03 concerns cancellation of an individual item. Whole-order cancellation and refund are US-05. | “As a cashier, I want to cancel and refund an order when a customer is unhappy” (user-stories.md, US-05). | Use case UC-04 traceability row | Mismatch | Change UC-04 traceability to US-05. Keep US-03 for individual item cancellation. |
| UC-11 is traced to US-09, which is the low-stock story. Daily sales reporting is US-10. | “As a manager, I want to receive the day's sales report at closing time, including the five best-selling items” (user-stories.md, US-10). | Use case UC-11 traceability row | Mismatch | Change UC-11 traceability to US-10. |
| The use-case scope claims coverage of US-01 through US-12, but the approved user-story file contains only US-01 through US-10. | The user-story table lists US-01 to US-10; N-11 and N-12 are listed under “Notes not covered.” | Use-case diagram scope statement | Mismatch | State that the use cases cover US-01 through US-10 plus N-11 and N-12 as system/original-note requirements, not as US-11 and US-12. |
| UC-12 assigns advance-booking responsibility to the Manager, although the approved source explicitly says the responsible staff role is unknown. | “N-11 (Manager role not specified): Advance bookings must be honoured, but the notes do not identify which staff role manages bookings.” (user-stories.md, Notes not covered). | UC-12 actor; Manager association; actor description | Invented | Remove the Manager assignment. Show the responsible staff actor as unspecified, or annotate the use case as pending stakeholder confirmation. Do not add a role-specific story. |
| UC-13 is traced to US-12, which does not exist in the approved user-story file. The login requirement is N-12. | “The application must run on the counter PC without internet, and staff must log in using individual accounts.” (user-stories.md, N-12). | UC-13 traceability row | Mismatch | Trace UC-13 to N-12, not US-12. Retain the general Staff actor only as a representation of the system-wide staff-login requirement. |
| UC-02's note states as settled that an order-specific adjustment does not change the menu price. The acceptance criterion says this is the intended boundary behaviour but is blocked because N-01 and N-02 conflict; it is not an approved final rule. | “Then the system applies the confirmed exception rule without changing the menu price” and “BLOCKED — Order-specific price overrides are not reconciled with N-01.” (acceptance-criteria.md, US-02.BOUNDARY). | UC-02 explanatory note | Mismatch | Mark the menu-price separation as a proposed interpretation pending confirmation. Do not present the permission rule as approved. |
| UC-04's note describes the cashier's authority as an unconditional rule, but the acceptance criteria block the interaction between whole-order cancellation and the item-level preparation restriction. | “Then the system follows the confirmed relationship between the item-level cancellation restriction and order-level cancellation authority” and “BLOCKED — N-05 and N-06 conflict.” (acceptance-criteria.md, US-05.NEGATIVE). | UC-04 explanatory note | Mismatch | Retain the distinction between item cancellation and order cancellation, but state that the interaction and permitted outcomes remain unresolved. |
| UC-07 invents a 10% discount. The source specifies only that a discount applies above Rs. 5,000; its amount and calculation method remain undecided. | “The discount mentioned in N-07 is applicable to orders above Rs. 5,000, but its amount and calculation method remain undecided.” (user-stories.md, Assumptions). | UC-07 billing note: “Discount rate is 10%” | Invented | Remove the 10% discount rate. Represent the discount amount/rate as unresolved until confirmed. |
| UC-07 invents the order of calculation by saying the service charge is calculated on the discounted subtotal. The source does not define the calculation order. | “its amount and calculation method remain undecided” (user-stories.md, Assumptions); US-06 requires an item total, 10% service charge and applicable discount. | UC-07 billing note: service charge on discounted subtotal | Invented | Remove the calculation-order statement. Keep the 10% service-charge requirement, and mark the discount calculation order as pending confirmation. |
| UC-10 defines low stock as available quantity less than or equal to a minimum level. The acceptance criteria explicitly say the threshold and ingredient consumption rules have not been defined. | “Low-stock thresholds and ingredient consumption quantities are not specified.” (user-stories.md, Notes not covered); “BLOCKED — The threshold and ingredient consumption rules have not been defined.” (acceptance-criteria.md, US-09.BOUNDARY). | UC-10 explanatory note | Invented | Replace the numeric comparison with “the confirmed low-stock condition”; leave threshold and consumption rules unresolved. |
| UC-11 defines “best-selling” as quantity sold and adds alphabetical tie-breaking. Neither rule is approved. | “The definition of best-selling and the sales-report calculation rules are not specified.” (user-stories.md, Notes not covered); “BLOCKED — The definition of best-selling and the ranking metric require confirmation.” (acceptance-criteria.md, US-10.BOUNDARY). | UC-11 explanatory note | Invented | Remove the quantity-sold metric and alphabetical tie-break. State only that the closing report includes the five best-selling items, with ranking rules pending confirmation. |
| UC-11's note fixes the report to the business day at closing. Closing-time delivery is supported, but the business-day boundary is not defined; the negative scenario is also blocked because pre-closing generation timing is unspecified. | “receive the day's sales report at closing time” (user-stories.md, US-10); “BLOCKED — N-10 does not specify whether reports can be generated before closing.” (acceptance-criteria.md, US-10.NEGATIVE). | UC-11 explanatory note | Mismatch | Retain the closing-time report requirement, but do not define the business-day boundary or prohibit earlier generation without confirmation. |
| The class diagram assigns booking recording and honouring to Manager, although N-11 leaves the responsible role unspecified. | “N-11 (Manager role not specified)” (user-stories.md, Notes not covered). | Manager methods `recordBooking()` and `honourBooking()`; Manager-to-TableBooking dependency | Invented | Remove these methods/dependency from Manager until a responsible role is confirmed, or show the role as unresolved. |
| The class diagram also assigns the Waiter responsibility for honouring bookings, which is equally unsupported. | “the notes do not identify which staff role manages bookings” (user-stories.md, Notes not covered). | Waiter-to-TableBooking dependency | Invented | Remove the Waiter-to-TableBooking dependency unless stakeholder evidence identifies the Waiter as responsible. |
| The class diagram's booking association asserts that bookings are associated with a particular RestaurantTable. N-11 says advance bookings must be honoured but does not specify the data model or whether a table is assigned at booking time. | “Advance bookings must be honoured” (user-stories.md, N-11 note). | RestaurantTable `1` — `0..*` TableBooking association | Invented | Treat table association and its multiplicity as provisional. Confirm booking data and table-allocation rules before fixing this relationship. |
| The class diagram specifies a `bookingDateTime` field. A date/time may be a sensible booking detail, but the supplied N-11 wording does not specify fields or booking information to store. | “Advance bookings must be honoured” (user-stories.md, N-11 note). | TableBooking attribute `bookingDateTime` | Invented | Mark the field as a proposed data requirement pending confirmation, or omit it from the approved model until booking details are specified. |
| The class diagram's SalesReport-to-MenuItem multiplicity is `0..5`. The story requires the five best-selling items, but the source does not define behaviour when fewer than five items have sales or establish the exact association cardinality. | “including the five best-selling items” (user-stories.md, US-10); “exactly five distinct menu items have sales during the business day” (acceptance-criteria.md, US-10.BOUNDARY). | SalesReport `1` — `0..5` MenuItem | Mismatch | Model the report's ranked item collection without asserting an unapproved lower/upper multiplicity, or confirm the fewer-than-five rule and then document the cardinality. |
| The Order-to-OrderItem composition requires at least one item (`1..*`). The acceptance criteria show an order with items, but do not state a universal minimum cardinality for every persisted order. | “Given Table 5 has no open order / When the waiter creates an order containing two menu items” (acceptance-criteria.md, US-01.NORMAL). | Order `1` *-- `1..*` OrderItem | Invented | Use a provisional multiplicity or obtain confirmation that an order can never exist without at least one item. Do not infer a universal invariant from the example scenario alone. |
| The Bill-to-Payment multiplicity allows multiple payments for one bill. Cash and card are supported payment methods, but split/partial payments or multiple transactions are not specified. | “accept cash or card payments and print a receipt after payment” (user-stories.md, US-07). | Bill `1` — `0..*` Payment | Invented | Confirm whether split/partial or repeated payments are allowed. Otherwise use a simpler one-payment relationship consistent with the confirmed rule. |
| Payment-to-Receipt allows zero or one receipt per payment. The requirement says a receipt is printed after payment, but does not define receipt persistence or cardinality. | “print a receipt after payment” (user-stories.md, US-07). | Payment `1` — `0..1` Receipt | Invented | Keep the post-payment receipt behaviour; confirm whether receipts are stored as entities and whether reprints/multiple copies are supported before fixing multiplicity. |
| Order-to-Refund permits multiple refunds for one order. The source requires a refund when an order is cancelled but does not define partial or multiple refunds. | “cancel and refund an order” (user-stories.md, US-05). | Order `1` — `0..*` Refund | Invented | Confirm full versus partial refunds and whether multiple refund transactions are possible. Model the cardinality only after that decision. |
| The class diagram gives Staff and StaffAccount a one-to-one association. N-12 supports individual accounts, but does not specify account lifecycle, whether disabled/archived accounts remain associated, or cardinality details over time. | “staff must log in using individual accounts” (user-stories.md, N-12). | Staff `1` — `1` StaffAccount | Invented | Describe the relationship as one individual account per active staff member only if confirmed; otherwise label the one-to-one multiplicity as a design assumption. |
| The class diagram gives OrderItem a `notifyWaiter()` method. The requirement is that the waiter is informed when an item becomes Ready, but no notification mechanism or owning component is specified. The method is a possible design choice, not an approved responsibility of OrderItem. | “the waiter must be informed when an item becomes Ready” (user-stories.md, Notes not covered); “its notification method is not assumed” (user-stories.md, Assumptions). | OrderItem method `notifyWaiter()` | Invented | Keep the required notification behaviour, but assign it to a notification responsibility only after choosing an approved mechanism. Do not imply OrderItem itself owns delivery of the notification. |
| The class diagram includes `Staff.logIn()` and `StaffAccount.logIn()`, duplicating the login operation without defining which class authenticates or owns the account operation. The requirement establishes individual login, not this duplicated method design. | “staff must log in using individual accounts” (user-stories.md, N-12). | Staff and StaffAccount `logIn()` methods | Mismatch | Choose one clear responsibility (for example, an authentication service coordinating StaffAccount data) and avoid duplicate login operations unless their distinct purposes are documented. |
| `Staff.staffRole` is an untyped attribute and duplicates role identity already represented by the four Staff subclasses. The source identifies roles but does not specify a separate mutable role field. | User stories identify Waiter, Kitchen Staff, Cashier and Manager as the actors for US-01 to US-10. | Staff attribute `staffRole` plus Staff subclasses | Invented | Either remove the redundant field or define it as a derived/enum role only if the implementation needs it. |
| `MenuItem.category` and `MenuItem.availability` are asserted as attributes, but the approved user story only requires adding, editing, removing menu items and changing prices; it does not specify categories or availability. | “add, edit and remove menu items and change their prices” (user-stories.md, US-08). | MenuItem attributes `category`, `availability` | Invented | Remove these attributes from the approved model or identify and approve the source requirements that need them. |
| `Order.orderStatus` is included without a defined order lifecycle. The acceptance criteria define item preparation statuses and refer to an open order, but do not specify the complete order-status model or closure transitions. | US-01 refers to an “open order”; US-04 defines item progress “from waiting to Preparing and then Ready.” | Order attribute `orderStatus` | Invented | Keep only the explicitly required open-order state until the full order lifecycle and closure rules are confirmed. |
| The class diagram gives Ingredient a `minimumStockLevel` field. A threshold is needed for a threshold-based implementation, but the requirement explicitly says the threshold has not been defined. The field is therefore a proposed configuration concept, not an approved value/rule. | “Low-stock thresholds and ingredient consumption quantities are not specified.” (user-stories.md, Notes not covered). | Ingredient attribute `minimumStockLevel` | Invented | Mark the field and its use as provisional; confirm how thresholds are configured and maintained. |
| The SalesReport note embeds quantity-sold ranking and alphabetical tie handling, both explicitly unconfirmed. | “The definition of best-selling and the sales-report calculation rules are not specified.” (user-stories.md, Notes not covered). | SalesReport explanatory note | Invented | Remove both ranking rules pending stakeholder confirmation. |
| The class diagram's `RestaurantTable 1` to `Order 0..1` relationship represents one open order per table, which is supported for open orders. However, it does not model historical/closed orders; do not interpret it as a limit of one order ever. | “Then one open order is associated with Table 5” and “the table still has only one open order” (acceptance-criteria.md, US-01.NORMAL and US-01.BOUNDARY). | RestaurantTable-to-Order association | Correct with scope qualification | Retain only if the association is explicitly limited to the current open order. Model historical orders separately if they must be retained. |
| The architecture maps BookingService to ManagerConsole “provisionally”, but the requirements do not identify the responsible role. A provisional label does not make the Manager assignment approved. | “the notes do not identify which staff role manages bookings” (user-stories.md, N-11 note). | ManagerConsole-to-BookingService dependency; BookingService responsibility table | Invented | Remove the ManagerConsole edge until the booking role is confirmed. Keep BookingService/BookingRepository as unassigned capability only if booking functionality remains in scope. |
| The architecture adds booking persistence and a bookings CSV. N-11 supports advance bookings, but does not specify the storage fields or booking repository design. | “Advance bookings must be honoured” (user-stories.md, N-11 note). | BookingRepository; bookings.csv | Invented | Label repository/file design as a proposed implementation choice and confirm the required booking data. Do not present its schema as requirement-derived. |
| PriceAdjustmentService depends on MenuRepository as well as OrderRepository. The acceptance boundary describes an order-specific price change without changing the menu price, while the permission conflict remains blocked. Access to MenuRepository is not justified for an order-only override and risks conflating order price with menu price. | “without changing the menu price” and “BLOCKED — Order-specific price overrides are not reconciled with N-01.” (acceptance-criteria.md, US-02.BOUNDARY). | PriceAdjustmentService → MenuRepository | Mismatch | Prefer OrderRepository for an order-specific override; remove MenuRepository dependency unless a confirmed rule requires reading menu data. Keep the permission decision blocked pending clarification. |
| ItemCancellationService needs to know whether preparation has started, but its only listed dependency is OrderRepository. The architecture assigns preparation-status storage to KitchenRepository. No dependency or alternative status-access path is shown. | “When cancellation of that item is requested / Then the item remains in the order” after it has entered Preparing (acceptance-criteria.md, US-03.NORMAL); KitchenRepository stores preparation statuses (architecture-final.md, Data Layer table). | ItemCancellationService dependencies | Gap | Add a dependency to KitchenRepository, or explicitly make OrderRepository the authoritative store for preparation status and remove the conflicting split. Ensure only Service accesses repositories. |
| CancellationService must apply the unresolved relationship between item preparation state and whole-order cancellation, but the architecture shows only OrderRepository and PaymentRepository. The design does not show how it obtains preparation status if that status is held in KitchenRepository. | “the system follows the confirmed relationship between the item-level cancellation restriction and order-level cancellation authority” (acceptance-criteria.md, US-05.NEGATIVE); KitchenRepository stores item preparation statuses (architecture-final.md). | CancellationService dependencies | Gap | Once the cancellation rule is confirmed, provide access to the authoritative item-status data (for example through KitchenRepository) or consolidate status in OrderRepository. Do not implement the blocked rule as settled. |
| BillingService is expected to calculate the item total, but it is connected only to BillRepository. The architecture places orders and ordered items in OrderRepository, so no source of the order's items/prices is shown. | “calculate the bill using the item total, 10% service charge and applicable discount” (user-stories.md, US-06); OrderRepository stores “table orders and their ordered items” (architecture-final.md, Data Layer table). | BillingService dependencies | Gap | Add BillingService → OrderRepository to retrieve order items and their applicable order prices; retain BillRepository for bill persistence. |
| SalesReportService is expected to produce the day's sales and best-selling items, but it depends only on SalesReportRepository. No dependency provides the underlying order/item/sales records from which the report can be calculated. | “the day's sales report ... includes the five best-selling items” (acceptance-criteria.md, US-10.NORMAL); OrderRepository stores orders and ordered items (architecture-final.md). | SalesReportService dependencies | Gap | Add access to the authoritative sales/order-item data (at minimum OrderRepository, and PaymentRepository if the confirmed definition of sales requires completed payments). Keep the ranking and business-day rules unresolved until confirmed. |
| KitchenService must ensure the waiter is informed when an item becomes Ready, but no notification component, port or delivery dependency is represented in the architecture. The notification channel is deliberately unspecified in the requirements. | “And the waiter is informed that the item is Ready” (acceptance-criteria.md, US-04.NORMAL); “the notification method is not assumed” (user-stories.md, Assumptions). | KitchenService and component diagram | Gap | Preserve the notification outcome as required, but add a clearly abstract notification responsibility/interface only after the channel and delivery approach are agreed. Do not invent a channel. |
| The architecture's PriceAdjustmentService description says it handles requests to change an item's price, but it does not clearly state that the N-01/N-02 permission conflict is unresolved in its operational responsibility table. The unresolved point appears later, so implementers could read the component as approved functionality. | “N-01 and N-02 describe conflicting price-changing permissions” (user-stories.md, Assumptions); US-02 scenarios are marked BLOCKED. | PriceAdjustmentService responsibility and dependency diagram | Mismatch | Mark the service's permission decision and operation as blocked pending stakeholder confirmation. Do not enable either role's final authority by architectural implication. |
| The architecture's CancellationService description says it handles order cancellation/refund without carrying the N-05/N-06 conflict into the component's responsibility table. | “Both stories are retained until the cancellation and refund rules are clarified.” (user-stories.md, Assumptions); US-05 negative and boundary scenarios are blocked. | CancellationService responsibility | Mismatch | Mark whole-order cancellation/refund interactions with item preparation as unresolved. Retain only the supported normal scenario as a stated requirement, not a fully specified rule set. |
| The data/storage design specifies menu CSV fields including category and availability, although those fields are not established by US-08. | “add, edit and remove menu items and change their prices” (user-stories.md, US-08). | menu-items.csv description: categories and availability | Invented | Restrict the approved schema to confirmed fields, or identify category/availability as proposed fields awaiting approval. |
| The architecture defines a complete list of repositories and CSV files, including booking and sales-report persistence. Some are reasonable implementation choices, but the requirements do not specify that reports or bookings must be persisted as separate records. | US-10 requires a closing report; N-11 requires advance bookings to be honoured. Neither specifies persistence format or report retention. | SalesReportRepository / sales-reports.csv; BookingRepository / bookings.csv | Invented | Label persistence choices as architecture decisions rather than requirement facts. Confirm retention and storage needs before treating these files as mandatory. |
| The architecture's traceability table maps N-11 to ManagerConsole provisionally, despite the role being explicitly unspecified. | “N-11 (Manager role not specified)” (user-stories.md, Notes not covered). | Requirements Traceability: N-11 row | Mismatch | Remove ManagerConsole from the approved mapping; show the actor as TBD. |
| The class diagram does not show a class or explicit responsibility for the system's individual-account authentication beyond duplicated `logIn()` methods. The architecture does provide StaffService and StaffAccountRepository, but the class diagram does not reflect that service boundary. | “staff must log in using individual accounts” (user-stories.md, N-12); architecture places login in StaffService and StaffAccountRepository. | Class diagram login design compared with architecture | Gap | Align the class model with the architecture by introducing an authentication/staff service responsibility or clearly assigning authentication to one class, with account data accessed through the repository. |
| The architecture says Console components pass requests to Service components and Data is accessed only through Service. This direction is followed by the shown component arrows; no direct Console-to-Data arrow is present. | “Console → Service → Data”; “No direct Console-to-Data dependency is permitted.” (architecture-final.md, Dependency Rules). | All shown component dependencies | Correct | Preserve this dependency direction. Recheck it whenever adding notification, authentication, reporting or booking components. |

## 3. Use-case coverage and traceability verification

| Use case | Stated trace | Review |
|---|---|---|
| UC-01 Manage Table Orders | US-01 | Correct. Matches waiter order creation and adding items to the existing open order. |
| UC-02 Apply Order-Specific Price Adjustment | US-02 | Correct story reference, but the permission rule and menu-price separation remain blocked/unconfirmed. |
| UC-03 Cancel Individual Order Item | US-03 | Correct. Must not imply cancellation is allowed after preparation starts. |
| UC-04 Cancel Entire Order and Process Refund | US-03 | Wrong. Must be US-05. |
| UC-05 Update Item Preparation Status | US-04 | Correct. |
| UC-06 Notify Waiter When Item Is Ready | US-04 | Correct requirement association, but the notification mechanism and triggering design are unspecified. |
| UC-07 Calculate Customer Bill | US-06 | Correct story reference. The discount rate and calculation order in the note are invented. |
| UC-08 Accept Payment and Print Receipt | US-07 | Correct. |
| UC-09 Maintain Restaurant Menu | US-08 | Correct. |
| UC-10 Identify Low-Stock Ingredients | US-09 | Correct story reference. The threshold comparison in the note is invented. |
| UC-11 Generate Daily Sales Report | US-09 | Wrong. Must be US-10. |
| UC-12 Record and Honour Advance Table Booking | US-11 | Wrong/nonexistent story ID. Requirement is N-11; actor is unspecified. |
| UC-13 Log In Using Individual Staff Account | US-12 | Wrong/nonexistent story ID. Requirement is N-12. |

### Use cases absent or incompletely represented

- The ten approved stories US-01 to US-10 are represented at a high level.
- N-11 advance bookings are represented, but the assigned Manager actor is unsupported.
- N-12 individual staff login is represented, but its traceability must be N-12, not US-12.
- The requirement that the application runs locally on the counter PC without internet is stated in a note, not as a use case. This is a system constraint rather than a staff goal, so a use case is not necessarily required; it must remain visible in the architecture.
- The system-wide exclusions (online delivery and staff salaries) are architecture constraints, not missing use cases.

## 4. Class, method and attribute verification

### Classes and methods supported at a high level

| Element | Requirement evidence | Review |
|---|---|---|
| Staff roles: Waiter, KitchenStaff, Cashier, Manager | US-01–US-10 identify these roles. | Supported. |
| StaffAccount | N-12 requires individual staff accounts. | Supported concept; account lifecycle/details are unspecified. |
| RestaurantTable, Order, OrderItem | US-01 requires an order for a table and additional items in the same open order. | Supported concepts; exact attributes and all multiplicities are not fully specified. |
| MenuItem and add/edit/remove/changePrice operations | US-08. | Supported. |
| Bill and calculateTotal | US-06. | Supported concept; discount value and calculation order unresolved. |
| Payment and cash/card acceptance | US-07. | Supported. |
| Receipt and printReceipt | US-07 requires receipt printing after payment. | Supported behaviour; receipt as a persisted domain entity and its multiplicity are unconfirmed. |
| Refund and processRefund | US-05. | Supported behaviour; partial/multiple refund rules are unspecified. |
| Ingredient and checkLowStock | US-09. | Supported concept; threshold and stock-consumption rules unresolved. |
| SalesReport and generateReport | US-10. | Supported concept; report metric and date boundary unresolved. |
| TableBooking | N-11 requires advance bookings to be honoured. | Supported concept; actor, fields and table allocation rules are unspecified. |
| Waiter.receiveReadyNotice / OrderItem.notifyWaiter | US-04 requires waiter to be informed when item is Ready. | Outcome supported; method owner and notification mechanism are not established. |

### Unsupported or unresolved class details

- `MenuItem.category` and `MenuItem.availability`: not specified by US-08.
- `Order.orderStatus`: only “open order” is explicitly used; a complete order lifecycle is not defined.
- `Ingredient.minimumStockLevel`: threshold concept is unresolved; no approved value or configuration rule exists.
- `SalesReport.businessDate`: plausible, but business-day boundary is not defined.
- `TableBooking.bookingDateTime`: plausible, but booking data fields are not specified by N-11.
- `Staff.staffRole`: potentially redundant with Staff subclasses; no separate field is required by the stories.
- `Staff.logIn()` and `StaffAccount.logIn()`: duplicated operation with no distinct responsibilities defined.
- `OrderItem.quantity` and `orderPrice`: plausible data needed for order and billing behaviour, but the source does not define the complete order-item schema.
- `OrderItem.preparationStatus`: supported by US-04's Waiting → Preparing → Ready progression.

## 5. Class relationship and multiplicity audit

“Correct” means the relationship is supported at the level shown. “Wrong” means it contradicts or misattributes a requirement. “Not established” means the supplied requirements do not settle the exact relationship or multiplicity.

| Relationship | Status | Supporting evidence / issue | Required action |
|---|---|---|---|
| Staff <|-- Waiter | Correct | US-01, US-02 and US-03 identify Waiter as a staff role. | Retain. |
| Staff <|-- KitchenStaff | Correct | US-04 identifies Kitchen Staff as a staff role. | Retain. |
| Staff <|-- Cashier | Correct | US-05, US-06 and US-07 identify Cashier as a staff role. | Retain. |
| Staff <|-- Manager | Correct | US-08, US-09 and US-10 identify Manager as a staff role. | Retain. |
| Staff `1` -- `1` StaffAccount | Not established | N-12 requires individual accounts, but does not define lifecycle/cardinality details. | Mark one-to-one as an assumption or confirm it. |
| RestaurantTable `1` -- `0..1` Order (“has open order”) | Correct with qualification | US-01 normal and boundary scenarios require one open order per table. | Keep explicitly limited to the current open order; do not constrain historical orders. |
| Order `1` *-- `1..*` OrderItem | Not established | US-01 examples include items, but no universal minimum cardinality is stated. | Confirm whether an empty order may exist; otherwise qualify multiplicity. |
| OrderItem `*` --> `1` MenuItem | Not established | Ordered items are menu items, but exact identity/reference cardinality is not stated. | Reasonable provisional model; confirm treatment of removed/changed menu items. |
| Order `1` -- `0..1` Bill | Not established | US-06 requires bill calculation but does not define bill cardinality/lifecycle. | Confirm whether an order can have multiple/revised bills. |
| Bill `1` -- `0..*` Payment | Not established | US-07 supports cash or card, not multiple or split payments. | Confirm partial/split payment rules. |
| Payment `1` -- `0..1` Receipt | Not established | US-07 requires a receipt after payment, but does not define receipt storage/cardinality. | Confirm reprint and receipt-record rules. |
| Order `1` -- `0..*` Refund | Not established | US-05 requires refund after order cancellation; partial/multiple refunds are unspecified. | Confirm refund model and multiplicity. |
| RestaurantTable `1` -- `0..*` TableBooking | Not established | N-11 says advance bookings must be honoured but does not define table assignment or cardinality. | Confirm booking allocation model. |
| SalesReport `1` -- `0..5` MenuItem | Not established / potential mismatch | US-10 requires five best-selling items; fewer-than-five behaviour and ranking definition are unresolved. | Confirm cardinality and ranking rules. |
| Waiter ..> Order | Correct | US-01 makes the Waiter responsible for creating and updating table orders. | Retain. |
| Waiter ..> OrderItem | Correct | US-02 and US-03 concern order-item price adjustment and cancellation requests. | Retain, with permission/cancellation rules marked unresolved. |
| Waiter ..> TableBooking (“honours”) | Wrong/unsupported actor | N-11 explicitly leaves the staff role unspecified. | Remove until role is confirmed. |
| KitchenStaff ..> OrderItem | Correct | US-04 says kitchen staff updates each ordered item's preparation status. | Retain. |
| Cashier ..> Bill | Correct | US-06 assigns bill calculation to Cashier. | Retain. |
| Cashier ..> Payment | Correct | US-07 assigns payment acceptance to Cashier. | Retain. |
| Cashier ..> Refund | Correct | US-05 assigns cancellation/refund request to Cashier. | Retain, with conflict against item-level restriction unresolved. |
| Manager ..> MenuItem | Correct | US-08 assigns menu maintenance to Manager. | Retain. |
| Manager ..> Ingredient | Correct | US-09 assigns low-stock checking to Manager. | Retain. |
| Manager ..> SalesReport | Correct | US-10 assigns the closing sales report to Manager. | Retain. |
| Manager ..> TableBooking | Wrong/unsupported actor | N-11 does not identify Manager as booking role. | Remove until role is confirmed. |

## 6. Architecture component and dependency audit

### Console-to-Service dependencies

| Dependency | Status | Evidence / review |
|---|---|---|
| StaffLoginConsole → StaffService | Correct | N-12 requires individual staff accounts; architecture maps login to StaffService. |
| WaiterConsole → OrderService | Correct | US-01. |
| WaiterConsole → PriceAdjustmentService | Correct with unresolved rule | US-02; N-01/N-02 permission conflict remains blocked. |
| WaiterConsole → ItemCancellationService | Correct | US-03. |
| KitchenConsole → KitchenService | Correct | US-04. |
| CashierConsole → CancellationService | Correct with unresolved interaction | US-05; interaction with US-03 is blocked. |
| CashierConsole → BillingService | Correct | US-06. |
| CashierConsole → PaymentService | Correct | US-07. |
| ManagerConsole → MenuService | Correct | US-08. |
| ManagerConsole → InventoryService | Correct | US-09. |
| ManagerConsole → SalesReportService | Correct | US-10. |
| ManagerConsole → BookingService | Wrong/unsupported actor | N-11 does not identify Manager as responsible. Remove or leave actor unassigned pending confirmation. |

### Service-to-Data dependencies

| Dependency | Status | Evidence / review |
|---|---|---|
| StaffService → StaffAccountRepository | Correct | N-12 individual staff accounts. |
| OrderService → OrderRepository | Correct | US-01 table orders and ordered items. |
| PriceAdjustmentService → OrderRepository | Correct | US-02 order-specific price adjustment. |
| PriceAdjustmentService → MenuRepository | Mismatch / likely unnecessary | US-02.BOUNDARY says an order-specific change should not change the menu price, while the rule remains blocked. Remove unless confirmed business logic needs menu lookup. |
| KitchenService → KitchenRepository | Correct | US-04 preparation statuses. |
| ItemCancellationService → OrderRepository | Incomplete | US-03 requires checking preparation stage; architecture stores preparation status in KitchenRepository. Add status access or make OrderRepository authoritative. |
| CancellationService → OrderRepository | Correct but potentially incomplete | US-05 order cancellation; it must also evaluate item preparation status once N-05/N-06 interaction is resolved. |
| CancellationService → PaymentRepository | Correct | US-05 refund record/processing. |
| BillingService → BillRepository | Incomplete | US-06; it also needs order items/prices from OrderRepository to calculate the item total. |
| PaymentService → PaymentRepository | Correct | US-07 payment records. |
| PaymentService → BillRepository | Correct | US-07 payment against a bill. |
| MenuService → MenuRepository | Correct | US-08 menu maintenance. |
| InventoryService → IngredientRepository | Correct | US-09 ingredient stock information. |
| SalesReportService → SalesReportRepository | Incomplete | US-10; it needs underlying sales/order-item data (at minimum OrderRepository; PaymentRepository if confirmed sales definition depends on completed payments). |
| BookingService → BookingRepository | Correct as a possible data design | N-11 supports booking capability, but fields and persistence approach are not specified. |
 
### Layer-boundary verification

| Rule / relationship | Status | Evidence |
|---|---|---|
| Console → Service | Correct | All shown Console dependencies point to Service components. |
| Service → Data | Correct | All shown Service dependencies point to repository components. |
| Console → Data direct dependency | Correctly absent | Architecture explicitly prohibits direct Console-to-Data access; no such arrow appears in the component diagram. |
| Service → Console dependency | Correctly absent | No Service-to-Console dependency is shown; architecture prohibits it. |
| Data → Service dependency | Correctly absent | No repository-to-Service dependency is shown; architecture prohibits it. |
| Data → Console dependency | Correctly absent | No repository-to-Console dependency is shown; architecture prohibits it. |
| KitchenService notification path to waiter | Gap | US-04 requires the waiter to be informed when Ready, but the architecture defines no notification responsibility/channel. The channel is intentionally unspecified by the source. |

## 7. Unsupported or missing design elements

### Unsupported elements that should not be treated as approved requirements

1. Manager responsibility for advance bookings.
2. Waiter responsibility for honouring advance bookings.
3. A 10% discount rate.
4. Service charge calculated after discount.
5. Low stock defined as quantity less than or equal to a minimum threshold.
6. Quantity-sold ranking and alphabetical tie-breaking for best-selling items.
7. A fixed business-day boundary for sales reporting.
8. Menu categories and availability attributes.
9. Booking date/time field, table allocation and booking multiplicity as settled requirements.
10. Multiple payments per bill and multiple refunds per order.
11. Exact receipt cardinality/persistence.
12. Exact one-to-one Staff–StaffAccount multiplicity as a fully specified lifecycle rule.
13. Order lifecycle beyond the explicitly mentioned open-order state.

### Missing or incomplete design elements

1. A way for ItemCancellationService to read the authoritative preparation status.
2. A way for CancellationService to consider item preparation status once the cancellation conflict is resolved.
3. A way for BillingService to retrieve ordered items and prices.
4. A way for SalesReportService to retrieve source sales/order data.
5. A notification responsibility/path to fulfil the Ready notification requirement, without prematurely choosing a channel.
6. A consistent authentication responsibility in the class model that aligns with StaffService and StaffAccountRepository.
7. Correct traceability IDs for N-11 and N-12, without fictitious US-11/US-12 references.

## 8. Recommended corrections, in priority order

1. Correct UC-04 to US-05 and UC-11 to US-10.
2. Replace the nonexistent US-11/US-12 references with N-11/N-12.
3. Remove the Manager and Waiter booking-role assignments until the stakeholder identifies the responsible role.
4. Remove or mark as blocked all invented billing, stock and reporting rules.
5. Preserve the N-01/N-02 and N-05/N-06 conflicts as unresolved; do not design them as settled permissions.
6. Add BillingService access to OrderRepository.
7. Add SalesReportService access to the source sales/order data.
8. Provide authoritative preparation-status access for item and whole-order cancellation services.
9. Define a notification responsibility for Ready status only after the notification mechanism is confirmed.
10. Mark unconfirmed class attributes and multiplicities as provisional, rather than approved requirement facts.
11. Align the class-diagram login design with the StaffService/StaffAccountRepository architecture.
12. Preserve the correct Console → Service → Data direction and avoid any direct Console-to-Data dependency.

## 9. Final verification conclusion

The broad three-layer architecture is consistent with the stated Console → Service → Data dependency rule, and the main staff workflows are represented. However, the diagrams contain incorrect story traceability, unsupported booking-role assignments and business-rule assumptions that contradict explicitly blocked acceptance criteria. The architecture also omits data dependencies needed to calculate bills and sales reports and to enforce preparation-stage cancellation rules.

The design should not be treated as fully requirements-compliant until the listed mismatches and gaps are corrected and the blocked business rules are confirmed. No existing source or design file has been modified by this review.
