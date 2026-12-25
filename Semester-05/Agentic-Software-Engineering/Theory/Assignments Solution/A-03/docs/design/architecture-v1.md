

# Restaurant Management System — Architecture V1

## 1. Architecture Overview

The restaurant management system will be a Java 25 console application running offline on the restaurant's counter PC.

The architecture follows three layers with dependencies flowing in one direction:

**Console → Service → Data**

- **Console Layer:** Handles staff interaction, input and output.
- **Service Layer:** Handles business operations and business rules.
- **Data Layer:** Reads and writes local CSV or Excel files.

The system supports four staff roles: Waiter, Kitchen Staff, Cashier and Manager. Customers do not use the system.

## 2. Architectural Alternatives

### Alternative A — Three-Layer Architecture with CSV Storage

**Structure**

- Console layer provides role-specific menus and collects staff input.
- Service layer handles restaurant operations and business rules.
- Data layer uses repositories to read and write local CSV files.

**Advantages**

- Simple offline deployment on one counter PC.
- CSV files are human-readable and can be inspected using spreadsheet software.
- No Excel-specific library is required.
- Suitable for storing tabular restaurant information.
- Fits the stated CSV/Excel storage requirement.

**Disadvantages**

- CSV parsing, escaping and validation require careful handling.
- Related records across multiple files can become inconsistent if a save is interrupted.
- Concurrent access and recovery behaviour are not defined.
- Manual file editing can introduce invalid or inconsistent data.

### Alternative B — Three-Layer Architecture with Excel Workbook Storage

**Structure**

- Console layer provides role-specific menus and collects staff input.
- Service layer handles restaurant operations and business rules.
- Data layer uses repositories to read and write local Excel workbook sheets.

An Excel-processing library such as Apache POI could be used.

**Advantages**

- Data can be organised into worksheets for orders, menu items, ingredients, payments and other records.
- Staff can inspect information using spreadsheet software.
- Workbook sheets provide a familiar tabular structure.

**Disadvantages**

- Requires an external Excel-processing library.
- Workbook reading and writing are more involved than basic CSV handling.
- Workbook file locking and interrupted writes need careful handling.
- The application remains dependent on local file availability.

### Alternative Comparison

| Consideration | Alternative A: CSV | Alternative B: Excel |
|---|---|---|
| Offline operation | Yes | Yes |
| Storage format | CSV files | Excel workbook |
| External library | Not necessarily | Yes |
| Human inspection | Spreadsheet software | Spreadsheet software |
| File handling complexity | Lower | Higher |
| Counter-PC suitability | Strong | Suitable |

## 3. Proposed Component Responsibilities

### 3.1 Console Layer

| Component | Responsibility | Story mapping |
|---|---|---|
| StaffLoginConsole | Collect staff login input | N-12; proposed US-12 |
| WaiterConsole | Handle table orders, price requests, item cancellation and ready notices | US-01, US-02, US-03, US-04 |
| KitchenConsole | Display waiting items and accept preparation status updates | US-04 |
| CashierConsole | Handle order cancellation, refunds, bills, payments and receipts | US-05, US-06, US-07 |
| ManagerConsole | Handle menu, stock and sales-report operations | US-08, US-09, US-10 |

### 3.2 Service Layer

| Component | Responsibility | Story mapping |
|---|---|---|
| StaffService | Handle individual staff login | N-12; proposed US-12 |
| OrderService | Create orders, add items and handle price and item-cancellation requests | US-01, US-02, US-03 |
| KitchenService | Update preparation progress and inform the waiter when an item is Ready | US-04 |
| BillingService | Calculate the customer bill | US-06 |
| PaymentService | Accept cash/card payments and arrange receipt printing | US-07 |
| CancellationService | Handle order cancellation and refund requests | US-05 |
| MenuService | Add, edit, remove menu items and change prices | US-08 |
| InventoryService | Identify low-stock ingredients | US-09 |
| SalesReportService | Produce the closing sales report | US-10 |
| BookingService | Represent the advance-booking requirement | N-11; proposed US-11 |

### 3.3 Data Layer

| Component | Responsibility | Story mapping |
|---|---|---|
| OrderRepository | Store and retrieve orders and order items | US-01, US-02, US-03, US-04, US-05 |
| MenuRepository | Store and retrieve menu items | US-02, US-08 |
| BillRepository | Store and retrieve bill data | US-06 |
| PaymentRepository | Store and retrieve payment and refund records | US-05, US-07 |
| IngredientRepository | Store and retrieve ingredient quantities | US-09 |
| SalesReportRepository | Store and retrieve sales-report data | US-10 |
| BookingRepository | Store and retrieve table bookings | N-11; proposed US-11 |
| StaffAccountRepository | Store and retrieve individual staff accounts | N-12; proposed US-12 |

**Traceability note:** The uploaded user-stories.md contains US-01 to US-10. N-11 and N-12 are identified as uncovered requirements in that file. The proposed US-11 and US-12 labels are taken from the supplied class diagram and are not verified story IDs in the uploaded requirements.

## 4. Component Dependency Rules

The architecture must maintain the following dependency direction:

**Console → Service → Data**

Rules:

1. Console components may call Service components.
2. Service components may call Data components.
3. Console components must not access repositories or files directly.
4. Data components must not call Service components.
5. Data components must not call Console components.
6. Service components must not depend on Console components.
7. No component may bypass a layer.

## 5. Naming Conventions

The following naming conventions are proposed:

| Element | Convention | Example |
|---|---|---|
| Console components | PascalCase with Console suffix | WaiterConsole |
| Service components | PascalCase with Service suffix | OrderService |
| Repository components | PascalCase with Repository suffix | OrderRepository |
| Methods | camelCase, verb-based | createOrder() |
| Attributes | camelCase | orderStatus |
| CSV files | lowercase descriptive names | orders.csv |
| Excel workbook | lowercase descriptive name | restaurant-data.xlsx |

## 6. Error-Handling Responsibilities

### Console Layer

- Validate staff input before sending requests to services.
- Display understandable error messages.
- Avoid displaying technical file-handling details as user-facing messages.

### Service Layer

- Check business conditions before performing operations.
- Reject operations that violate confirmed business rules.
- Return operation results or meaningful errors to the Console layer.
- Avoid silently accepting invalid business data.

### Data Layer

- Handle missing or unavailable files.
- Detect invalid file content and parsing errors.
- Report unsuccessful reads and writes to the Service layer.
- Avoid silently discarding data when a save fails.

**Unspecified behaviour:** The requirements do not define file recovery, backup, concurrent access or interrupted-write policies. These must be confirmed before implementation guarantees are made.

## 7. Storage Conventions

The system must use local CSV or Excel storage and operate without internet access.

### Alternative A — CSV

Possible files:

| File | Purpose | Story mapping |
|---|---|---|
| menu-items.csv | Menu item information | US-02, US-08 |
| orders.csv | Order information | US-01, US-03, US-05 |
| order-items.csv | Ordered item information and preparation status | US-01, US-02, US-03, US-04 |
| bills.csv | Bill information | US-06 |
| payments.csv | Payment information | US-05, US-07 |
| ingredients.csv | Ingredient stock information | US-09 |
| sales-reports.csv | Sales-report information | US-10 |
| bookings.csv | Advance-booking information | N-11; proposed US-11 |
| staff-accounts.csv | Individual staff account information | N-12; proposed US-12 |

These are proposed file names, not names specified by the requirements.

### Alternative B — Excel

A local workbook could contain corresponding worksheets:

- MenuItems
- Orders
- OrderItems
- Bills
- Payments
- Ingredients
- SalesReports
- Bookings
- StaffAccounts

The final workbook structure must preserve the same data responsibilities as the CSV alternative.

## 8. PlantUML Component Diagram

```plantuml
@startuml
skinparam componentStyle rectangle
top to bottom direction

package "Console Layer" {
  [StaffLoginConsole]
  [WaiterConsole]
  [KitchenConsole]
  [CashierConsole]
  [ManagerConsole]
}

package "Service Layer" {
  [StaffService]
  [OrderService]
  [KitchenService]
  [BillingService]
  [PaymentService]
  [CancellationService]
  [MenuService]
  [InventoryService]
  [SalesReportService]
  [BookingService]
}

package "Data Layer" {
  [OrderRepository]
  [MenuRepository]
  [BillRepository]
  [PaymentRepository]
  [IngredientRepository]
  [SalesReportRepository]
  [BookingRepository]
  [StaffAccountRepository]
  [Local File Storage]
}

[StaffLoginConsole] --> [StaffService]
[WaiterConsole] --> [OrderService]
[WaiterConsole] --> [KitchenService]
[KitchenConsole] --> [KitchenService]
[CashierConsole] --> [CancellationService]
[CashierConsole] --> [BillingService]
[CashierConsole] --> [PaymentService]
[ManagerConsole] --> [MenuService]
[ManagerConsole] --> [InventoryService]
[ManagerConsole] --> [SalesReportService]
[ManagerConsole] --> [BookingService]

[StaffService] --> [StaffAccountRepository]
[OrderService] --> [OrderRepository]
[KitchenService] --> [OrderRepository]
[BillingService] --> [BillRepository]
[BillingService] --> [OrderRepository]
[PaymentService] --> [PaymentRepository]
[CancellationService] --> [OrderRepository]
[CancellationService] --> [PaymentRepository]
[MenuService] --> [MenuRepository]
[InventoryService] --> [IngredientRepository]
[SalesReportService] --> [SalesReportRepository]
[BookingService] --> [BookingRepository]

[OrderRepository] --> [Local File Storage]
[MenuRepository] --> [Local File Storage]
[BillRepository] --> [Local File Storage]
[PaymentRepository] --> [Local File Storage]
[IngredientRepository] --> [Local File Storage]
[SalesReportRepository] --> [Local File Storage]
[BookingRepository] --> [Local File Storage]
[StaffAccountRepository] --> [Local File Storage]

note bottom
  Dependency direction:
  Console -> Service -> Data

  No reverse dependencies.
  No direct Console -> Data access.
end note

@enduml
```

## 9. Architectural Trade-offs

| Decision | Benefit | Trade-off |
|---|---|---|
| Three-layer architecture | Separates interaction, business operations and storage | Requires clear boundaries between layers |
| Local file storage | Supports offline operation | File consistency and recovery need further decisions |
| CSV option | Simple and lightweight | Requires careful parsing and validation |
| Excel option | Familiar spreadsheet structure | Requires an Excel library and more complex file handling |
| Separate repositories | Separates file responsibilities | More components to maintain |

## 10. Requirements Verification

| Requirement | Architectural coverage |
|---|---|
| US-01 — Table orders | WaiterConsole, OrderService, OrderRepository |
| US-02 — Order item price adjustment | WaiterConsole, OrderService, MenuRepository |
| US-03 — Item cancellation restriction | WaiterConsole, OrderService, OrderRepository |
| US-04 — Kitchen preparation progress and waiter notification | KitchenConsole, KitchenService, OrderRepository |
| US-05 — Order cancellation and refund | CashierConsole, CancellationService, OrderRepository, PaymentRepository |
| US-06 — Bill calculation | CashierConsole, BillingService, BillRepository |
| US-07 — Cash/card payment and receipt | CashierConsole, PaymentService, PaymentRepository |
| US-08 — Menu maintenance | ManagerConsole, MenuService, MenuRepository |
| US-09 — Low-stock identification | ManagerConsole, InventoryService, IngredientRepository |
| US-10 — Closing sales report | ManagerConsole, SalesReportService, SalesReportRepository |
| N-11 — Advance bookings | BookingService, BookingRepository; role-specific story not present in uploaded user-stories.md |
| N-12 — Offline operation and individual staff accounts | StaffLoginConsole, StaffService, StaffAccountRepository; system-wide requirement |

### Unresolved Requirements

The architecture does not invent business rules for the following unresolved matters:

- Price-changing permissions between N-01 and N-02.
- The interaction between item cancellation and order cancellation under N-05 and N-06.
- The discount amount and calculation order under N-07.
- Low-stock thresholds and ingredient consumption under N-09.
- The best-selling calculation and tie handling under N-10.
- The notification method under N-04.
- Booking workflow details under N-11.
- Staff account administration and detailed role permissions under N-12.
- Concurrent file access and recovery expectations.
- The precise point at which an order becomes closed.

These matters remain subject to stakeholder confirmation.

## 11. Version 1 Recommendation

Alternative A, the three-layer architecture with CSV storage, is recommended as the simpler implementation option for the offline counter-PC application.

The final storage choice and the treatment of N-11/N-12 should be confirmed before the final architecture is produced.

```