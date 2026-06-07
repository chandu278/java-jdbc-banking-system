# 🏦 Bank Management System (Java + JDBC + MySQL)

## 📌 Project Overview
The Bank Management System is a console-based Java application built using **Core Java, JDBC, and MySQL**.  
It follows a **layered architecture (DAO, Service, Model)** and demonstrates real-world banking operations with proper exception handling and transaction management.

---

## ✨ Features

- 🆕 Create new bank account (auto-generated account number using SecureRandom)
- 💰 Deposit money into account
- 💸 Withdraw money with balance validation
- 🔍 Check account balance
- 👤 View complete account details
- ❌ Delete bank account
- 🔄 Transfer money between accounts with transaction safety (commit/rollback)

---

## 🛠 Tech Stack

- Java (Core Java)
- JDBC
- MySQL
- OOP Concepts
- Exception Handling
- Layered Architecture (DAO, Service, Model)

---

## 🏗 Project Architecture
src/
├── dao/ # Database access layer
├── service/ # Business logic layer
├── model/ # POJO classes
├── exception/ # Custom exceptions
├── util/ # DB connection utility
└── main/ # Application entry point


---

## 🗄 Database Schema

**Table: account**

| Column        | Type         | Description              |
|--------------|--------------|--------------------------|
| account_no    | BIGINT (PK)  | Unique account number    |
| name          | VARCHAR      | Account holder name      |
| balance       | DOUBLE       | Account balance          |
| account_type  | VARCHAR      | Savings/Current account  |

---

## 🚀 How to Run

1. Clone the repository
2. Create MySQL database and table
3. Update DB credentials in `DBConnection.java`
4. Compile and run `Main.java`

---

## 🧠 Key Concepts Used

- JDBC Connection & PreparedStatement
- Transaction Management (commit & rollback)
- Custom Exception Handling
- DAO Design Pattern
- Input validation
- SecureRandom for account generation

---

## 🔮 Future Improvements

- Spring Boot REST API version
- Web UI (React / Angular)
- User authentication & login system
- Role-based access (Admin/User)

---

## 👨‍💻 Author

**Chandu Jakkula**

---

## ⭐ Repository
If you like this project, feel free to star the repository ⭐
```

