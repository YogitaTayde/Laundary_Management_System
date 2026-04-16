# 🧺 Laundry Management System

## 📌 Project Overview

This is a **Mini Laundry Order Management System** built using **Spring Boot**.
It allows a dry cleaning store to manage customer orders, track order status, calculate billing, and view dashboard insights.

The project is built with an **AI-first approach**, leveraging tools like ChatGPT to speed up development and improve problem-solving.

---

## 🚀 Features

### 🧾 Order Management

* Create new laundry orders
* Add multiple garments (Shirt, Pants, Saree, etc.)
* Automatically calculate total bill
* Auto-generated Order ID

---

### 🔄 Order Status Tracking

Each order goes through:

* RECEIVED

* PROCESSING

* READY

* DELIVERED

* Update order status via API

---

### 📋 View Orders

* View all orders
* Filter by:

  * Status
  * Customer name
  * Phone number

---

### 📊 Dashboard

* Total number of orders
* Total revenue
* Orders grouped by status

---

### 🔐 Authentication

* Basic login using Spring Security
* In-memory user authentication

---

### ⚠️ Exception Handling

* Custom exception: `AppException`
* Global exception handling using `@ControllerAdvice`
* Returns proper HTTP status codes

---

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring MVC (Thymeleaf)
* Spring Security
* Spring Data JPA (Hibernate)
* PostgreSQL
* Maven

---

## 🏗️ Project Structure

```plaintext
controller/
service/
entity/
repository/
exception/
globalException/
config/
```

## ⚙️ Setup Instructions

### 1️⃣ Clone Repository

```bash
git clone https://github.com/YogitaTayde/Laundary_Management_System.git
cd Laundary_Management_System
```

---

### 2️⃣ Configure PostgreSQL

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/laundrydb
spring.datasource.username=postgres
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Run Application

```bash
mvn spring-boot:run
```

---

### 4️⃣ Access Application

* URL: http://localhost:8080
* Login:

  * Username: admin
  * Password: admin123

---

## 📮 API Endpoints

| Method | Endpoint              | Description    |
| ------ | --------------------- | -------------- |
| POST   | `/orders`             | Create order   |
| PUT    | `/orders/{id}/status` | Update status  |
| GET    | `/orders`             | Get all orders |
| GET    | `/orders/dashboard`   | Dashboard      |

---

## 🧾 Sample Request

```json
{
  "customerName": "Yogita",
  "phone": "9876543210",
  "items": [
    { "type": "Shirt", "quantity": 2 },
    { "type": "Pants", "quantity": 1 }
  ]
}
```

## 🤖 AI Usage Report

### Tools Used

* ChatGPT
* GitHub Copilot

---

### How AI Helped

* Generated initial project structure
* Created controllers, services, and entities
* Helped implement Spring Security
* Suggested exception handling approach

---

### Issues with AI Suggestions

* Incorrect JPA mapping initially
* Missing `@JoinColumn` caused foreign key errors
* Wrong ID generation (String + @GeneratedValue)

---

### Improvements Made

* Fixed entity relationships using `@JoinColumn`
* Switched to Long ID with auto generation
* Simplified exception handling (single AppException)
* Optimized service logic

---

## ⚖️ Tradeoffs

* Used basic authentication (no JWT)
* Simple UI (not advanced frontend)
* Limited validation
* Minimal error response format

---

## 🚀 Future Improvements

* Add JWT authentication
* Improve UI (React / Bootstrap)
* Add validation using `@Valid`
* Add search by garment type
* Add estimated delivery date
* Deploy on cloud (Render / AWS)

---


## 🧠 Key Learnings

* JPA relationships (`@OneToMany`, `@JoinColumn`)
* Spring Boot + PostgreSQL integration
* Exception handling using `@ControllerAdvice`
* Effective use of AI tools in development

---

## ✅ Conclusion

This project demonstrates a simple yet practical backend system built using modern Java technologies with AI assistance, focusing on clean design, quick execution, and real-world applicability.

---
