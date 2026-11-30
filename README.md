# ShopSphere - Console Inventory Manager

A Java console application to manage a product catalog and track stock levels in memory, built with an object-oriented design.

> Week 1 task of the **SkillMe Java Internship** - *ShopSphere: Multi-Tier E-Commerce & Inventory Hub*

---

## Features

- Add products with name, price and quantity (unique ID is auto-generated, starting from 1)
- List all products with ID, name, price (2 decimal places) and stock
- Increase stock by **product ID** or **product name**
- Decrease stock by **product ID** or **product name**
- Stock validation: decreasing below the available quantity is rejected with a clear message
- Set a low-stock threshold and view all products below it
- Menu runs in a loop until the user chooses Exit

---

## Project Structure

```
Shop_Sphere/
├── src/main/java/com/sanjaikumar/
│   ├── Main.java             # Entry point
│   ├── Controller.java       # Menu loop and user interaction
│   ├── Inventory.java        # Stores products, handles search and listing
│   └── Product_Model.java    # Product model with stock logic
├── pom.xml
└── README.md
```

---

## Architecture and Flow

```
Main  ->  Controller  ->  Inventory  ->  Product
```

1. **Main** creates the `Scanner` and a `Controller` object, then hands control over.
2. **Controller** shows the menu, reads the user's choice and calls the matching method.
3. **Inventory** holds the `List<Product>` and handles adding, searching (by ID or name) and listing.
4. **Product** is the model (`id`, `name`, `price`, `stockQuantity`). It owns the stock rules, so `increaseStock()` and `decreaseStock()` live here and the quantity can't go negative.

### Design decisions
- Stock-changing logic is kept inside `Product`, so the rule is enforced in one place.
- `Inventory` only finds the product, then calls the operation on it.
- IDs are auto-incremented, so users can't create duplicates.

---

## Requirements

- Java <your version, e.g. 17> or higher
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

---

## Menu Options

| Option | Description                                                    |
|--------|----------------------------------------------------------------|
| List products | Shows all products with ID, name, price and stock(quantity)    |
| Add product | Adds a new product (ID auto-generated)                         |
| Increase stock | Adds stock by product ID or name                               |
| Decrease stock | Reduces stock by ID or name; rejected if stock is insufficient |
| Set threshold | Sets the low-stock limit                                       |
| View low stock | Lists products below the threshold                             |
| Exit | Closes the program                                             |

---

## Sample Session

### 1. Main menu and Adding products
![Main menu](Screenshots/menu.png)


### 2. Listing products
![List products](Screenshots/list-products.png)

### 3. Increasing stock and Decreasing stock by both Name and ID
![Increase stock](Screenshots/increase-stock.png)


### 4. Rejected decrease (not enough stock)
![Rejected decrease](Screenshots/decrease-rejected.png)

### 5. Low-stock alert
![Low stock](Screenshots/low-stock.png)

---

## Testing Performed

- Added three products (e.g. Mobile, Laptop, Detergent) and verified the listing
- Increased and decreased stock using both ID and name
- Tried decreasing more than the available stock: rejected, quantity unchanged
- Set a threshold and verified only products below it are listed
- Exited cleanly from the menu

---

## Concepts Used

- Classes, objects, constructors and encapsulation
- `ArrayList` for storing and searching products
- Control flow with loops and `if / else`
- User input with `Scanner`
- `String.format("%.2f", price)` for price formatting

---

## Future Improvements (Upcoming Weeks)

- Orders with multiple items that reduce stock automatically
- File storage so data survives restarts
- Spring Boot REST API with H2 database
- Validation, tests and Swagger documentation

---

## Author

**Sanjai Kumar**
GitHub: [sanjai-89](https://github.com/sanjai-89)