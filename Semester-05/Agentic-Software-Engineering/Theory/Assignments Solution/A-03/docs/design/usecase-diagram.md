# Restaurant System — Use Case Diagram

## Scope

This diagram represents the approved revised requirements for the family restaurant
system. It covers the four staff roles and the functional requirements traced to
user stories US-01 through US-12.

Customers do not interact with the system.

## Actors

- **Waiter** — manages table orders, requests order-specific price adjustments,
  and cancels individual items where permitted.
- **Kitchen Staff** — updates the preparation status of ordered items.
- **Cashier** — calculates bills, cancels orders, processes refunds, and accepts
  payments.
- **Manager** — maintains the menu, checks ingredient stock, generates the daily
  sales report, and handles advance table bookings.
- **Staff** — a general actor representing an individual staff member who logs in
  using their own account. The four staff roles inherit this login requirement.

## Use Cases and Traceability

| Use Case ID | Use Case | Actor(s) | User Story |
|---|---|---|---|
| UC-01 | Manage Table Orders | Waiter | US-01 |
| UC-02 | Apply Order-Specific Price Adjustment | Waiter | US-02 |
| UC-03 | Cancel Individual Order Item | Waiter | US-03 |
| UC-04 | Cancel Entire Order and Process Refund | Cashier | US-03 |
| UC-05 | Update Item Preparation Status | Kitchen Staff | US-04 |
| UC-06 | Notify Waiter When Item Is Ready | Waiter | US-04 |
| UC-07 | Calculate Customer Bill | Cashier | US-06 |
| UC-08 | Accept Payment and Print Receipt | Cashier | US-07 |
| UC-09 | Maintain Restaurant Menu | Manager | US-08 |
| UC-10 | Identify Low-Stock Ingredients | Manager | US-09 |
| UC-11 | Generate Daily Sales Report | Manager | US-09 |
| UC-12 | Record and Honour Advance Table Booking | Manager | US-11 |
| UC-13 | Log In Using Individual Staff Account | Staff | US-12 |

## PlantUML Diagram

```plantuml
@startuml
left to right direction

skinparam packageStyle rectangle
skinparam actorStyle awesome

actor Staff
actor Waiter
actor "Kitchen Staff" as KitchenStaff
actor Cashier
actor Manager

Waiter --|> Staff
KitchenStaff --|> Staff
Cashier --|> Staff
Manager --|> Staff

rectangle "Family Restaurant Management System" {

    usecase "UC-01\nManage Table Orders" as UC01
    usecase "UC-02\nApply Order-Specific\nPrice Adjustment" as UC02
    usecase "UC-03\nCancel Individual\nOrder Item" as UC03

    usecase "UC-04\nCancel Entire Order\nand Process Refund" as UC04

    usecase "UC-05\nUpdate Item\nPreparation Status" as UC05
    usecase "UC-06\nNotify Waiter When\nItem Is Ready" as UC06

    usecase "UC-07\nCalculate Customer Bill" as UC07
    usecase "UC-08\nAccept Payment and\nPrint Receipt" as UC08

    usecase "UC-09\nMaintain Restaurant Menu" as UC09
    usecase "UC-10\nIdentify Low-Stock\nIngredients" as UC10
    usecase "UC-11\nGenerate Daily\nSales Report" as UC11

    usecase "UC-12\nRecord and Honour\nAdvance Table Booking" as UC12

    usecase "UC-13\nLog In Using\nIndividual Staff Account" as UC13
}

Waiter --> UC01
Waiter --> UC02
Waiter --> UC03
Waiter --> UC06

KitchenStaff --> UC05

Cashier --> UC04
Cashier --> UC07
Cashier --> UC08

Manager --> UC09
Manager --> UC10
Manager --> UC11
Manager --> UC12

Staff --> UC13

note right of UC01
  One table has one open order.
  Additional items are added
  to that existing order.
end note

note right of UC02
  Order-specific adjustment only.
  It does not change the stored
  menu price.
end note

note right of UC03
  An individual item cannot be
  cancelled after preparation
  has started.
end note

note right of UC04
  Cashier may cancel an entire
  order and process a refund.
  This is distinct from
  individual item cancellation.
end note

note right of UC05
  Item preparation progresses
  through Waiting, Preparing,
  and Ready.
end note

note right of UC06
  The waiter must be informed
  when an item becomes Ready.
  No notification channel
  is specified.
end note

note right of UC07
  Approved billing assumptions:
  - Discount applies above Rs. 5,000.
  - Discount rate is 10%.
  - Discount is applied to item subtotal.
  - 10% service charge is calculated
    on the discounted subtotal.
end note

note right of UC10
  Approved stock assumption:
  An ingredient is low when its
  available quantity is less than
  or equal to its recorded minimum
  stock level.
end note

note right of UC11
  Approved reporting assumptions:
  - Report is for the business day
    at closing.
  - Best-selling means quantity sold.
  - Include up to five items.
  - Ties are ordered alphabetically.
end note

note right of UC12
  Manager records and honours
  advance bookings.
  Booking is associated with a
  table and date/time, and is
  considered separately from
  an open order.
end note

note bottom of UC13
  Each staff member uses an
  individual account.
  The application runs locally
  on the counter PC without internet.
end note

@enduml