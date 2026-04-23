# Coupon System (Spring Boot)

## 📌 Overview
This project implements a one-time coupon system where:
- A coupon can be used only once per user
- Applies 100% discount
- Handles concurrent requests safely

---

## 🚀 Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database (In-Memory)

---

## 📂 APIs

### 1. Validate Coupon
POST /validate-coupon

#### Request:
{
  "userId": 1,
  "couponCode": "FREE100",
  "amount": 500
}

#### Response:
Valid / Invalid  
Final Amount

---

### 2. Apply Coupon
POST /apply-coupon

#### Function:
- Validates coupon
- Applies discount
- Creates transaction
- Marks coupon as used

---

## 🧪 How to Run

1. Clone repo:
git clone https://github.com/Shobi-selvan/coupon-system.git

2. Run project:
mvn spring-boot:run

3. Open:
http://localhost:8080

---

## 🗄️ Database (H2)

Open:
http://localhost:8080/h2-console

JDBC URL:
jdbc:h2:mem:testdb

---

## 📊 Sample Data

INSERT INTO COUPON (code, is_active) VALUES ('FREE100', true);

---

## 🧠 Key Features
- One-time coupon per user
- Concurrency-safe logic
- Clean REST API design

---

## 👩‍💻 Author
Shobika Selvan
