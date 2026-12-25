# Class Diagram

```plantuml
@startuml
skinparam classAttributeIconSize 0

abstract class Staff {
  +staffRole
  +logIn()
}

class Waiter {
  +createOrder()
  +addItem()
  +adjustItemPrice()
  +cancelItem()
  +receiveReadyNotice()
}

class KitchenStaff {
  +updatePreparationStatus()
}

class Cashier {
  +calculateBill()
  +cancelOrder()
  +processRefund()
  +acceptPayment()
  +printReceipt()
}

class Manager {
  +maintainMenu()
  +checkLowStock()
  +generateSalesReport()
  +recordBooking()
  +honourBooking()
}

class StaffAccount {
  +logIn()
}

class RestaurantTable {
  +tableNumber
}

class Order {
  +orderStatus
  +addItem()
  +cancelOrder()
}

class OrderItem {
  +quantity
  +orderPrice
  +preparationStatus
  +adjustPrice()
  +cancelItem()
  +updatePreparationStatus()
  +notifyWaiter()
}

class MenuItem {
  +name
  +category
  +price
  +availability
  +add()
  +edit()
  +remove()
  +changePrice()
}

class Bill {
  +itemTotal
  +discount
  +serviceCharge
  +totalAmount
  +calculateTotal()
}

class Payment {
  +paymentMethod
  +acceptPayment()
}

class Receipt {
  +printReceipt()
}

class Refund {
  +processRefund()
}

class Ingredient {
  +availableQuantity
  +minimumStockLevel
  +checkLowStock()
}

class SalesReport {
  +businessDate
  +generateReport()
}

class TableBooking {
  +bookingDateTime
  +recordBooking()
  +honourBooking()
}

Staff <|-- Waiter
Staff <|-- KitchenStaff
Staff <|-- Cashier
Staff <|-- Manager

Staff "1" -- "1" StaffAccount : uses

RestaurantTable "1" -- "0..1" Order : has open order
Order "1" *-- "1..*" OrderItem : contains
OrderItem "*" --> "1" MenuItem : refers to

Order "1" -- "0..1" Bill : billed by
Bill "1" -- "0..*" Payment : paid through
Payment "1" -- "0..1" Receipt : produces
Order "1" -- "0..*" Refund : may have

RestaurantTable "1" -- "0..*" TableBooking : booked for

SalesReport "1" -- "0..5" MenuItem : best-selling items

Waiter ..> Order : manages
Waiter ..> OrderItem : adjusts / cancels
Waiter ..> TableBooking : honours
KitchenStaff ..> OrderItem : updates status
Cashier ..> Bill : calculates
Cashier ..> Payment : accepts
Cashier ..> Refund : processes
Manager ..> MenuItem : maintains
Manager ..> Ingredient : checks
Manager ..> SalesReport : generates
Manager ..> TableBooking : records

note right of OrderItem
  Preparation status:
  Waiting -> Preparing -> Ready
  An item cannot be cancelled
  after preparation has started.
end note

note right of Bill
  Discount: 10% when item subtotal
  is greater than Rs. 5,000.
  Service charge: 10% of the
  discounted subtotal.
end note

note right of Ingredient
  Low stock when available quantity
  is less than or equal to the
  minimum stock level.
  Stock is maintained manually.
end note

note right of SalesReport
  Covers the restaurant business day.
  Best-selling items are ranked by
  quantity sold, with alphabetical
  ordering for ties.
end note

note right of TableBooking
  A booking is separate from an order.
  It is associated with a table
  and booking date/time.
end note

@enduml


**Coverage verification**

- The planned diagram includes elements for US-01 through US-12, including the added booking and individual staff login requirements.
- The original acceptance-criteria file still contains blocked scenarios and does not contain criteria for the added US-11 and US-12. The diagram follows the approved plan and its assumptions; it does not independently resolve or rewrite those source criteria.
- The relationships and multiplicities are shown explicitly. In particular, a table has at most one open order, an order contains one or more items, and a sales report identifies up to five best-selling menu items.