# 🏦 Bank Management System (Java + JDBC + MySQL)

A **console-based banking application** built using **Core Java**, **JDBC**, and **MySQL**.  
This project follows a clean **DAO + Service layered architecture** to keep business logic, data access, and models well organized.

---

## ✨ Features

- 🆕 **Create Account** (auto-generated account number using `SecureRandom`)
- 💰 **Deposit Money**
- 💸 **Withdraw Money** (with balance validation)
- 📊 **Check Balance**
- 👤 **View Account Details**
- 🗑️ **Delete Account**
- 🔄 **Transfer Money** (transaction handling with `commit` / `rollback`)

---

## 🛠️ Tech Stack

- Java
- JDBC
- MySQL
- OOP Principles

---

## 🧱 Architecture

- **DAO Layer** – database operations and SQL handling
- **Service Layer** – validation and business rules
- **Model Layer** – entity representation (Account)
- **Exception Handling Layer** – custom exceptions for clear error flow

---

## 🗄️ Database Schema

**Table:** `account`

| Field        | Type               | Key |
|--------------|--------------------|-----|
| account_no   | BIGINT             | PK  |
| name         | VARCHAR(100)       |     |
| balance      | DOUBLE             |     |
| account_type | VARCHAR(50)        |     |

---

## 📁 Project Structure

```text
src/
├── dao/
├── service/
├── model/
├── exception/
├── util/
└── main/
```

---

## 🧠 Key Concepts Used

- `PreparedStatement`
- Transaction Management (`commit` / `rollback`)
- Custom Exceptions
- Encapsulation
- Layered Architecture

---

## ▶️ How to Run

1. Set up a MySQL database (example: `bankdb`).
2. Create the `account` table using the schema above.
3. Update database credentials and URL in:  
   `src/util/DBConnection.java`
4. Compile and run `Main.java` from:  
   `src/main/Main.java`

---

## 🚀 Future Improvements

- Add a Spring Boot REST API version
- Add a frontend UI using React or Angular
- Add user authentication and authorization system

---

## 👨‍💻 Author

**[Your Name Here]**

