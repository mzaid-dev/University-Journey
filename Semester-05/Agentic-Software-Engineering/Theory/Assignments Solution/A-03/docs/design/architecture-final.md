

# Restaurant Management System — Final Development Architecture

## 1. Architecture Overview

The Restaurant Management System will use a **three-layer architecture**:

1. **Console Layer** — accepts staff input and displays information.
2. **Service Layer** — implements business rules and coordinates operations.
3. **Data Layer** — reads and writes information using local CSV files.

The system will run on the restaurant's counter PC without an internet connection.

### Architecture constraints

- The application will use Java 25.
- The application will run locally on the counter PC.
- Data will be stored in CSV files.
- Customers will not directly use the system.
- The system will support Waiter, Kitchen Staff, Cashier and Manager roles.
- Online delivery and staff salary management are outside the project scope.

## 2. Architectural Alternatives

### Alternative A — Three Layers with CSV File Storage

**Description:**  
The application uses Console, Service and Data layers. The Data Layer stores information in separate CSV files.

**Advantages:**
- Simple file format.
- Easy to inspect and edit stored data.
- No internet connection is required.
- No external database server is required.
- Suitable for a small local application.

**Disadvantages:**
- Reading and updating CSV files requires careful handling.
- Simultaneous updates may cause data conflicts.
- Relationships between records must be managed by the application.
- File corruption or interrupted writes may affect stored information.

### Alternative B — Three Layers with Excel Workbook Storage

**Description:**  
The application uses the same three layers, but stores information in an Excel workbook with separate worksheets.

**Advantages:**
- Information can be organised into worksheets.
- Staff can inspect data using spreadsheet software.
- Tabular information is easier to review.
- Multiple types of information can be kept in one workbook.

**Disadvantages:**
- Requires an Excel-handling library, such as Apache POI.
- Workbook reading and writing are more complex than basic CSV handling.
- Simultaneous access and interrupted updates still require consideration.
- The application must manage workbook and worksheet structures.

### Comparison

| Consideration | Alternative A: CSV | Alternative B: Excel |
|---|---|---|
| Offline operation | Supported | Supported |
| Implementation complexity | Lower | Higher |
| Human readability | Good | Good |
| External library | Not necessarily required | Usually required |
| Data organisation | Separate files | Worksheets |
| File handling | Simpler | More complex |

### Recommended choice

**Alternative A — CSV File Storage** is recommended for the initial implementation because it is simpler and suitable for a small, offline counter-PC application.

This is an architectural recommendation. The final storage choice should be confirmed with the project stakeholder.

## 3. Layer Responsibilities

### 3.1 Console Layer

The Console Layer communicates with staff through the application's console.

It is responsible for:
- Displaying menus and available operations.
- Accepting staff input.
- Displaying order, kitchen, billing and menu information.
- Displaying success messages and errors.
- Passing requests to the appropriate Service component.

It must not directly read or write CSV files or implement business rules.

| Component | Responsibility | Requirement mapping |
|---|---|---|
| StaffLoginConsole | Accept staff login details and display login results. | N-12 — system-wide requirement; no user-story ID |
| WaiterConsole | Allow waiters to create orders, add items, request price changes and request item cancellation. | US-01, US-02, US-03 |
| KitchenConsole | Allow kitchen staff to view ordered items and update preparation status. | US-04 |
| CashierConsole | Allow cashiers to calculate bills, cancel orders, process refunds, accept payments and print receipts. | US-05, US-06, US-07 |
| ManagerConsole | Allow managers to maintain the menu, check ingredient stock and view sales reports. | US-08, US-09, US-10 |

### 3.2 Service Layer

The Service Layer contains the application's business logic.

It is responsible for:
- Applying business rules.
- Validating operations.
- Coordinating data access.
- Preventing invalid operations.
- Returning results to the Console Layer.

| Component | Responsibility | Requirement mapping |
|---|---|---|
| StaffService | Handle staff login using individual staff accounts. | N-12 — system-wide requirement; no user-story ID |
| OrderService | Create table orders and add items to existing open orders. | US-01 |
| PriceAdjustmentService | Handle requests to change an item's price on an order. | US-02 |
| KitchenService | Manage item preparation statuses and the requirement to inform the waiter when an item is Ready. | US-04 |
| ItemCancellationService | Apply the restriction on cancelling an item after preparation starts. | US-03 |
| CancellationService | Handle cashier requests to cancel an order and process a refund. | US-05 |
| BillingService | Calculate the item total, service charge and applicable discount. | US-06 |
| PaymentService | Accept cash or card payments and arrange receipt printing after payment. | US-07 |
| MenuService | Add, edit and remove menu items and change menu prices. | US-08 |
| InventoryService | Identify ingredients that are running low. | US-09 |
| SalesReportService | Generate the closing sales report containing the five best-selling items. | US-10 |
| BookingService | Support the advance-booking requirement. | N-11 — no user-story ID; responsible staff role is unspecified |

**Important:** Price adjustment, cancellation, discount calculation, stock thresholds, report ranking and booking responsibilities contain unresolved requirements. Their final business rules must be confirmed before implementation.

### 3.3 Data Layer

The Data Layer manages local CSV file storage.

It is responsible for:
- Reading stored information.
- Writing updated information.
- Providing stored records to Service components.
- Reporting file access and data-format errors.

It must not contain business rules or communicate directly with the Console Layer.

| Component | Responsibility | Requirement mapping |
|---|---|---|
| StaffAccountRepository | Read staff account information. | N-12 — system-wide requirement; no user-story ID |
| OrderRepository | Store and retrieve table orders and their ordered items. | US-01, US-03, US-05 |
| MenuRepository | Store and retrieve menu items and their prices. | US-02, US-08 |
| KitchenRepository | Store and retrieve item preparation statuses. | US-04 |
| BillRepository | Store and retrieve calculated bills. | US-06 |
| PaymentRepository | Store and retrieve payment and refund records. | US-05, US-07 |
| IngredientRepository | Store and retrieve ingredient stock information. | US-09 |
| SalesReportRepository | Store and retrieve sales report information. | US-10 |
| BookingRepository | Store and retrieve advance-booking information. | N-11 — no user-story ID |

## 4. Dependency Rules

The architecture must follow this dependency direction:

**Console → Service → Data**

### Console Layer
- Can call Service Layer components.
- Cannot directly access CSV files.
- Cannot directly call Data Layer components.
- Must not contain business rules.

### Service Layer
- Can call Data Layer components.
- Contains business rules and validation.
- Must not depend on Console Layer components.

### Data Layer
- Handles file operations.
- Does not call Service Layer components.
- Does not call Console Layer components.

No direct Console-to-Data dependency is permitted.

## 5. Component Naming Conventions

The following naming conventions will be used throughout the application.

| Element | Convention | Example |
|---|---|---|
| Component/class names | PascalCase | OrderService |
| Method names | camelCase | createOrder() |
| Variable names | camelCase | orderTotal |
| Constants | UPPER_SNAKE_CASE | SERVICE_CHARGE_RATE |
| Repository names | Name + Repository | MenuRepository |
| Service names | Name + Service | BillingService |
| CSV filenames | lowercase with hyphens | menu-items.csv |

Names should describe the responsibility of the component or operation.

## 6. Error-Handling Approach

Errors will be handled in the layer where they occur.

### Console Layer

The Console Layer will:
- Validate basic user input.
- Display clear error messages.
- Prevent invalid input from being passed as a valid request.
- Display the result returned by the Service Layer.

### Service Layer

The Service Layer will:
- Check business rules before performing operations.
- Reject operations that violate confirmed rules.
- Return meaningful success or failure results.
- Avoid changing data when an operation is invalid.

### Data Layer

The Data Layer will:
- Detect missing or unavailable files.
- Detect malformed CSV records.
- Handle read and write failures.
- Report data access errors to the Service Layer.

The application should not silently ignore failed file operations.

A detailed recovery strategy for interrupted writes, corrupted files and simultaneous updates must be decided separately because the requirements do not define it.

## 7. Storage Conventions

The recommended storage format is CSV.

Each type of information will be stored in a separate file.

| File | Stored information | Related components |
|---|---|---|
| staff-accounts.csv | Individual staff account information | StaffAccountRepository |
| menu-items.csv | Menu item names, categories, prices and availability | MenuRepository |
| orders.csv | Order identifiers, table references and order information | OrderRepository |
| order-items.csv | Items belonging to each order | OrderRepository |
| bills.csv | Bill totals, service charges and discounts | BillRepository |
| payments.csv | Payment information and methods | PaymentRepository |
| refunds.csv | Refund information | PaymentRepository |
| ingredients.csv | Ingredient names, quantities and stock information | IngredientRepository |
| sales-reports.csv | Generated sales report information | SalesReportRepository |
| bookings.csv | Advance table-booking information | BookingRepository |

### Storage rules

- All files will be stored locally on the counter PC.
- The application will not require an internet connection to access stored data.
- Each file will have a consistent column structure.
- Records will use identifiers to connect related information.
- CSV values containing commas or quotation marks must be handled using valid CSV escaping rules.
- File reading and writing will be performed by Data Layer components only.

The exact CSV columns and the strategy for simultaneous access and interrupted writes must be finalised before implementation.

## 8. PlantUML Component Diagram

```plantuml
@startuml
title Restaurant Management System - Component Architecture

package "Console Layer" {
    component StaffLoginConsole
    component WaiterConsole
    component KitchenConsole
    component CashierConsole
    component ManagerConsole
}

package "Service Layer" {
    component StaffService
    component OrderService
    component PriceAdjustmentService
    component KitchenService
    component ItemCancellationService
    component CancellationService
    component BillingService
    component PaymentService
    component MenuService
    component InventoryService
    component SalesReportService
    component BookingService
}

package "Data Layer" {
    component StaffAccountRepository
    component OrderRepository
    component MenuRepository
    component KitchenRepository
    component BillRepository
    component PaymentRepository
    component IngredientRepository
    component SalesReportRepository
    component BookingRepository
}

StaffLoginConsole --> StaffService

WaiterConsole --> OrderService
WaiterConsole --> PriceAdjustmentService
WaiterConsole --> ItemCancellationService

KitchenConsole --> KitchenService

CashierConsole --> CancellationService
CashierConsole --> BillingService
CashierConsole --> PaymentService

ManagerConsole --> MenuService
ManagerConsole --> InventoryService
ManagerConsole --> SalesReportService
ManagerConsole --> BookingService

StaffService --> StaffAccountRepository
OrderService --> OrderRepository
PriceAdjustmentService --> MenuRepository
PriceAdjustmentService --> OrderRepository
KitchenService --> KitchenRepository
ItemCancellationService --> OrderRepository
CancellationService --> OrderRepository
CancellationService --> PaymentRepository
BillingService --> BillRepository
PaymentService --> PaymentRepository
PaymentService --> BillRepository
MenuService --> MenuRepository
InventoryService --> IngredientRepository
SalesReportService --> SalesReportRepository
BookingService --> BookingRepository

note bottom
Dependency direction:
Console -> Service -> Data

No direct Console-to-Data dependency.
end note

@enduml
```

## 9. Architectural Trade-offs

| Decision | Benefit | Trade-off |
|---|---|---|
| Three-layer architecture | Separates user interaction, business logic and storage. | Requires clear boundaries between layers. |
| CSV storage | Simple and suitable for local offline storage. | Relationships and data integrity must be managed by the application. |
| Separate repositories | Keeps file access responsibilities organised. | More repository components must be maintained. |
| Separate services | Keeps business operations organised by responsibility. | Operations involving multiple services require coordination. |
| Console interface | Fits the stated counter-PC application context. | Does not provide a graphical interface. |

## 10. Requirements Traceability

| Requirement | Architectural components |
|---|---|
| US-01 — Create and update table orders | WaiterConsole, OrderService, OrderRepository |
| US-02 — Change an item's price on an order | WaiterConsole, PriceAdjustmentService, MenuRepository, OrderRepository |
| US-03 — Prevent cancellation after preparation starts | WaiterConsole, ItemCancellationService, OrderRepository |
| US-04 — Track kitchen preparation progress | KitchenConsole, KitchenService, KitchenRepository |
| US-05 — Cancel and refund an order | CashierConsole, CancellationService, OrderRepository, PaymentRepository |
| US-06 — Calculate the customer bill | CashierConsole, BillingService, BillRepository |
| US-07 — Accept payment and print a receipt | CashierConsole, PaymentService, PaymentRepository, BillRepository |
| US-08 — Maintain the restaurant menu | ManagerConsole, MenuService, MenuRepository |
| US-09 — Identify low-stock ingredients | ManagerConsole, InventoryService, IngredientRepository |
| US-10 — Generate the daily sales report | ManagerConsole, SalesReportService, SalesReportRepository |
| N-11 — Advance bookings | BookingService, BookingRepository, ManagerConsole provisionally; role not confirmed |
| N-12 — Offline operation and individual staff accounts | StaffLoginConsole, StaffService, StaffAccountRepository and local CSV storage |

N-11 and N-12 are mapped to architectural components because they appear in the original requirements notes. They do not have corresponding user-story IDs in the supplied `user-stories.md`.

## 11. Unresolved Requirements Before Implementation

The following points must be confirmed before the related functionality is fully implemented:

1. **Price changes:** N-01 gives the manager authority over menu price changes, while N-02 requests an order-specific price change by a waiter.
2. **Cancellation:** N-05 restricts cancellation after preparation starts, while N-06 allows the cashier to cancel an order at any time. Their interaction needs clarification.
3. **Discount:** The discount amount and calculation order for orders above Rs. 5,000 are unspecified.
4. **Stock management:** Ingredient low-stock thresholds and ingredient consumption quantities are unspecified.
5. **Waiter notification:** The method of informing the waiter when an item becomes Ready is unspecified.
6. **Sales reporting:** The definition of best-selling, report date boundary and tie handling are unspecified.
7. **Advance bookings:** The staff role responsible for recording and managing bookings is unspecified.
8. **Staff accounts:** Account creation, password changes, account disabling and detailed access permissions are unspecified.
9. **File access:** Simultaneous access, data integrity and interrupted-write recovery requirements are unspecified.
10. **Order closure:** The exact point at which an order becomes closed is unspecified.

These details must be confirmed rather than replaced with unapproved assumptions.

## 12. Final Architecture Verification

| Verification item | Result |
|---|---|
| Three layers are defined | Pass |
| Dependency direction is Console → Service → Data | Pass |
| Console has no direct Data dependency | Pass |
| Offline local file storage is included | Pass |
| CSV is selected as the recommended storage option | Proposed; stakeholder confirmation required |
| Components are mapped to supplied story IDs | Pass for US-01 to US-10 |
| N-11 and N-12 are identified separately | Pass |
| Error handling is defined for all three layers | Pass |
| Naming conventions are defined | Pass |
| Storage conventions are defined | Pass |
| Architectural alternatives and trade-offs are included | Pass |
| One PlantUML component diagram is included | Pass |
| Unresolved requirements are documented | Pass |

**Conclusion:** The recommended architecture is a three-layer Java 25 console application using local CSV storage. It separates console interaction, business operations and file access while preserving the original requirements and identifying decisions that still require stakeholder confirmation.

