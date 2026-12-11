# ShopSphere - Inventory and Order Manager

A Java console application to manage a product catalog, place and cancel customer orders, and keep stock levels accurate. Data is saved to text files, so it survives restarts.

> Weeks 1 and 2 of the **SkillMe Java Internship**: *ShopSphere: Multi-Tier E-Commerce & Inventory Hub*

---

## Features

### Inventory (Week 1)
- Add products with name, price and quantity (unique ID auto-generated)
- List all products with ID, name, price and stock
- Increase / decrease stock by **product ID** or **product name**
- Decreasing more than the available stock is rejected with a clear message
- Set a low-stock threshold and view products below it

### Orders and Storage (Week 2)
- **View products** available to order
- **Place an order** with multiple products: after each product, choose to add another or complete the order
- **Stock check before confirming:** every item is checked against the inventory first
    - All items available: the order is confirmed and stock is reduced
    - Any item short on stock: the **whole order fails** and no stock changes
- **View my orders** with each order's items, total and status
- **Cancel order** restores the stock that the order had reduced
- **File storage:** products and orders are saved to text files and loaded again on the next start

---

## Project Structure

```
Shop_Sphere/
├── src/main/java/com/sanjaikumar/
│   ├── Main.java           # Entry point
│   ├── Controller.java     # Menus and user interaction
│   ├── Inventory.java      # Product list, search and stock operations
│   ├── Product_Model.java  # Product model with stock logic
│   ├── Orders.java         # One order: ID, list of items, status
│   ├── OrderItem.java      # One line of an order: product, price, quantity
│   ├── OrderStatus.java    # Enum for the order status
│   ├── OrderService.java   # Stock check, order placement, list of all orders
│   └── FileStorage.java    # Saving and loading products and orders
├── screenshots/
├── Products.txt            # created automatically on first save
├── AllOrders.txt           # created automatically on first save
├── pom.xml
└── README.md
```

---

## Architecture and Flow

```
Main -> Controller -> Inventory      -> Product_Model
                   -> OrderService   -> Orders -> OrderItem
                   -> FileStorage    -> Products.txt, AllOrders.txt
```

1. **Main** creates the `Scanner` and the `Controller`.
2. **On startup**, `FileStorage` loads products and orders from the text files, and an empty list is used if a file doesn't exist yet.
3. **Controller** shows the menu and calls `Inventory` or `OrderService`.
4. **Orders** holds a list of `OrderItem` objects and one `OrderStatus`. Every order has its own ID.
5. **OrderService** checks the stock for every item first. Stock is only reduced if all items pass. After that, the finished order is added to the list of all orders.
6. **On exit**, products and orders are saved back to the files.

### Design decisions
- Stock rules live inside `Product_Model`, so the quantity can never go negative.
- The order check and the stock reduction are two separate passes, so a failed order never leaves partial changes.
- The status belongs to the whole order (`Orders`), not to individual items, so an order is either fully confirmed, failed or cancelled.
- IDs continue from the highest saved ID after loading, so IDs are never reused.

---

## Order Status

| Status | Meaning |
|--------|---------|
| `PENDING` | Order is being built |
| `COMPLETED` | Stock was available and the order is confirmed |
| `FAILED` | At least one item had insufficient stock, no changes made |
| `CANCELLED` | Order was cancelled and its stock restored |

---

## File Storage

Both files are plain text, one record per line, with `|` as the separator.

**Products.txt**
```
<name>|<id>|<price>|<stock>
```

**AllOrders.txt**: one line per order item, and lines with the same order ID form one order
```
<orderId>|<productId>|<name>|<price>|<quantity>|<status>
```

Example:
```
1|1|Mobile|15000.0|2|COMPLETED
1|3|Detergent|120.0|1|COMPLETED
2|1|Mobile|15000.0|10|FAILED
```

- Orders 1 and 2 are separate orders. Order 1 has two products.
- If a file is missing on first run, the app starts empty and creates it on the first save.
- A line that can't be read is skipped with a message, and the rest of the file still loads.

---

## Requirements

- Java 17 or higher
- Maven (optional)
- IntelliJ IDEA (optional)

---

## Build and Run

### Option 1: IntelliJ IDEA
1. Clone the repository and open it in IntelliJ.
2. Open `Main.java`.
3. Click the green Run button.

### Option 2: Command line
```bash
git clone https://github.com/sanjai-89/Shop_Sphere.git
cd Shop_Sphere
javac -d out src/main/java/com/sanjaikumar/*.java
java -cp out com.sanjaikumar.Main
```

Run it from the project root so the data files are found in the same place every time.

---

## Menu Options

### Inventory
| Option | Description |
|--------|-------------|
| List products | Shows all products with ID, name, price and stock |
| Add product | Adds a new product (ID auto-generated) |
| Increase stock | Adds stock by product ID or name |
| Decrease stock | Reduces stock by ID or name; rejected if stock is insufficient |
| Set threshold / View low stock | Sets the limit and lists products below it |

### Customer
| Option | Description |
|--------|-------------|
| View products | Lists everything available to order |
| Order products | Add products one by one, then complete the order |
| View my orders | Shows every order with its items and status |
| Cancel order | Cancels an order and restores its stock |

### Exit
Saves products and orders to the text files, then closes the program.

---

## Sample Session

### 1. Menu
![Menu](Screenshots/menu.png)

### 2. Placing an order
![Place order](Screenshots/place-order.png)

### 3. Order rejected (insufficient stock)
![Order rejected](Screenshots/order-rejected.png)

### 4. Viewing orders
![View orders](Screenshots/view-orders.png)

### 5. Cancelling an order (stock restored)
![Cancel order](Screenshots/cancel-order.png)

### 6. Orders Data kept after restart
![Products After restart](Screenshots/p-after-restart.png)

### 7. Products data after restart
![Orders After restart](Screenshots/o-after-restart.png)

---

## Testing Performed

- Placed an order with several products and verified the stock was reduced
- Ordered more than the available stock: whole order failed, no stock changed
- Verified a failed order is recorded with the status `FAILED`
- Cancelled an order and verified the stock was restored
- Closed and restarted the program: products, stock and order history were kept
- Deleted the data files: the program started empty without crashing

---

## Concepts Used

- **Composition:** an `Orders` object holds a list of `OrderItem` objects, so one order can contain many products
- **Enums:** `OrderStatus` (`PENDING`, `COMPLETED`, `FAILED`, `CANCELLED`) keeps the status to a fixed set of valid values
- **Exception handling:** `try / catch` around all file reading and writing, so a missing or corrupted file starts empty or skips the bad line instead of crashing the program
- **Shared objects across the project:** one `Inventory` object and one `OrderService` object are created once and passed through the whole application, so every menu option works on the same data
- **File I/O:** `BufferedReader` and `BufferedWriter` with try-with-resources for saving and loading products and orders
- **Collections:** `ArrayList` for products, orders and items, and a `Map` to group file lines into orders by order ID
- **Encapsulation:** stock rules live inside `Product_Model`, so the quantity can never go negative
- **Static counters:** auto-generated IDs that continue from the highest saved ID after loading

## Upcoming Weeks

- Spring Boot REST API with H2 database
- Validation, tests and Swagger documentation

---

## Author

**Sanjai Kumar**
GitHub: [sanjai-89](https://github.com/sanjai-89)