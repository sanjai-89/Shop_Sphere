
## 📅 Weekly Progress

### Week 1 – Product and Inventory Management (Java)

Built a console-based inventory management system using Java and OOP concepts.

**Tasks Completed:**
- Created a `Product` class with product ID, name, price and stock quantity.
- Implemented an `Inventory` class using `ArrayList<Product>`.
- Added functionality to add and list products.
- Implemented stock increase and decrease operations.
- Added validation to prevent negative stock quantities.
- Created a menu-driven console interface.

### Week 2 – Order Management and Stock Validation (Java)

Extended the inventory system with order management functionality.

**Tasks Completed:**
- Implemented customer order processing.
- Integrated product availability and stock-checking logic.
- Validated requested quantities against available inventory.
- Updated stock quantities when orders were successfully placed.
- Handled invalid orders and insufficient stock scenarios.
- Reused existing inventory management functionality.

### Week 3 – Spring Boot REST API with H2 Database

Converted the console-based inventory and order management system into a RESTful backend application using Spring Boot, Spring Data JPA and H2.

**Tasks Completed:**

**1. Spring Boot Setup**
- Created a Spring Boot project using [Spring Initializr](https://start.spring.io/).
- Integrated Spring Web, Spring Data JPA and H2 Database dependencies.
- Configured the H2 in-memory database.
- Enabled the H2 database console for inspecting tables and records.

**2. Database Integration**
- Converted `Product`, `Order` and `OrderItem` into JPA entities using `@Entity`.
- Created `ProductRepository` and `OrderRepository` using `JpaRepository`.
- Established entity relationships using `@OneToMany` and `@ManyToOne`.
- Integrated database operations into the existing inventory and order management logic.

**3. Product Management REST APIs**

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/products` | Create a new product |
| GET | `/products` | Retrieve all products |
| GET | `/products/{id}` | Retrieve a product by ID |

**4. Order Management REST APIs**

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/orders` | Place an order with product IDs and quantities |
| GET | `/orders/{id}` | Retrieve an order and its associated items |

**5. Business Logic and Exception Handling**
- Reused the stock-checking logic developed in previous weeks.
- Validated product availability before processing orders.
- Updated product stock after successful order placement.
- Rejected orders when sufficient stock was unavailable.
- Used `ResponseEntity` to return appropriate HTTP status codes.
- Implemented `404 NOT FOUND` for non-existent products and orders.
- Implemented `400 BAD REQUEST` for orders that cannot be fulfilled.

**6. API Testing**
- Tested all REST endpoints using Postman.
- Verified product creation and retrieval.
- Verified successful order placement and stock reduction.
- Tested order retrieval with associated order items.
- Tested insufficient stock scenarios and verified `400 BAD REQUEST`.
- Tested non-existent product and order IDs and verified `404 NOT FOUND`.

### 📸 Week 3 – API Testing Screenshots

**1. Products List Response**

![Products List](Screenshots/products-list.png)

**2. Order Placement Response**

![Order Placement](Screenshots/Week3/order-placement.png)

**3. Orders List Response**

![Orders List](Screenshots/Week3/orders-list.png)

**4. 400 – Bad Request (Insufficient Stock)**

![400 Bad Request](Screenshots/Week3/400-error.png)

**5. 404 – Not Found**

![404 Not Found](Screenshots/Week3/404-error.png)

### ✅ Week 3 Completion Checklist

- [x] Created a Spring Boot application with required dependencies.
- [x] Integrated Spring Data JPA and H2 database.
- [x] Created Product, Order and OrderItem entities.
- [x] Implemented ProductRepository and OrderRepository.
- [x] Implemented ProductService and OrderService.
- [x] Created ProductController and OrderController.
- [x] Implemented product creation and retrieval endpoints.
- [x] Implemented order placement and retrieval endpoints.
- [x] Implemented appropriate HTTP error responses.
- [x] Verified database tables and records using H2 console.
- [x] Tested successful and unsuccessful API requests using Postman.

### 💡 Concepts Learned

- Spring Boot application development
- RESTful API design and HTTP methods
- Spring Data JPA and Hibernate
- ORM and entity relationships
- Repository pattern
- Layered architecture (Controller, Service and Repository)
- Dependency Injection
- Exception handling and HTTP status codes
- H2 relational database
- API testing using Postman

### 🚀 Upcoming Work

- Input validation and centralized exception handling
- Unit testing and integration testing
- API documentation using Swagger / OpenAPI
