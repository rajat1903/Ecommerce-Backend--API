# Ecommerce API (Spring Boot)

This is a comprehensive Ecommerce REST API built with Java and Spring Boot. It provides functionality for user authentication, product management, shopping cart operations, and order processing. This project was migrated from a Python Flask application to a robust Spring Boot architecture using MySQL.

## 🚀 Tech Stack

-   **Language**: Java 21
-   **Framework**: Spring Boot 3.2.1
-   **Database**: MySQL
-   **Security**: Spring Security + JWT (JSON Web Tokens)
-   **Build Tool**: Maven

## ✨ Features

-   **User Authentication**: Secure Sign-up and Sign-in using JWT.
-   **Product Catalog**: View, Add, Update, and Delete products.
-   **Shopping Cart**: Add items to cart, view cart, and remove items.
-   **Order Management**: Place orders from cart and view order history with detailed line items.
-   **Security**: Role-based access control (public vs. authenticated endpoints).

## 🛠️ Prerequisites

Before you begin, ensure you have the following installed:
-   [Java Development Kit (JDK) 21](https://www.oracle.com/java/technologies/downloads/) or higher
-   [Maven](https://maven.apache.org/)
-   [MySQL Server](https://dev.mysql.com/downloads/mysql/)

## ⚙️ Setup & Configuration

1.  **Clone the Repository** (if applicable) or navigate to the project directory:
    ```bash
    cd ecommerce-spring-boot
    ```

2.  **Database Setup**:
    -   Open your MySQL client ( Workbench, CLI, etc.).
    -   Create a database named `ecommerce`:
        ```sql
        CREATE DATABASE ecommerce;
        ```

3.  **Configure Application**:
    -   Open `src/main/resources/application.properties`.
    -   Update the database username and password to match your local MySQL setup:
        ```properties
        spring.datasource.username=your_root_username
        spring.datasource.password=your_password
        ```

## 📦 How to Run

You can run the application using Maven or by building a JAR file.

### Option 1: Run with Maven
```bash
mvn spring-boot:run
```

### Option 2: Build and Run JAR
```bash
mvn clean package
java -jar target/ecommerce-api-0.0.1-SNAPSHOT.jar
```

The server will start on **`http://localhost:8080`**.

## 🔗 API Endpoints

### 🔐 Authentication
| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/signup` | Register a new user account. |
| `POST` | `/api/signin` | Login and receive a JWT `access_token`. |

### 🛍️ Products
| Method | Endpoint | Description | Auth |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/products` | Get a list of all products. | Public |
| `POST` | `/api/addproduct` | Add a new product (Admin). | **Required** |
| `PUT` | `/api/updateproduct/{id}` | Update an existing product. | **Required** |
| `DELETE` | `/api/deleteproduct/{id}` | Delete a product. | **Required** |

### 🛒 Cart
| Method | Endpoint | Description | Auth |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/cart` | View current user's cart. | **Required** |
| `POST` | `/api/cart/add` | Add a product to the cart. | **Required** |
| `DELETE` | `/api/cart/delete` | Remove a product from the cart. | **Required** |

### 📦 Orders
| Method | Endpoint | Description | Auth |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/placeorder` | Place an order for items in the cart. | **Required** |
| `GET` | `/api/getorders` | View user's order history. | **Required** |

## 🧪 Testing

You can test the API using tools like **Postman** or **cURL**.

**Example: Adding a Product**
*Headers*: `Authorization: Bearer <your_jwt_token>`, `Content-Type: application/json`
```json
{
  "name": "Smartphone",
  "description": "Latest model",
  "price": 999.99,
  "category": "Electronics"
}
```
