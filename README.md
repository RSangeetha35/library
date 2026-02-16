# Library Management System

This is a **Spring Boot based Library Management System** project that allows:

- Managing Books
- Managing Members
- Issuing Books
- Returning Books
- Fine Calculation & Payment

---

## 🛠️ Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL 
- Maven

---

## 📂 Project Structure

src/main/java/com/example/library
- entity → Database entities (Book, Member, IssueRecord)
- repository → JPA repositories
- service → Business logic (LibraryService)
- controller → REST APIs

---

## 🚀 Features

### 1. Book Management
- Add new book
- View all books
- Delete book

### 2. Member Rules
- Maximum **3 books** per member
- Cannot issue book if **fine pending**

### 3. Issue Book
- Checks:
  - Valid member & book
  - Book availability
  - Member fine status
- Sets:
  - Issue date = Today
  - Due date = 14 days

### 4. Return Book
- Calculates **late fine = ₹5 per day**
- Updates:
  - Member fine
  - Issued book count
  - Available copies

### 5. Pay Fine
- Member can pay pending fine
- Prevents over-payment

---

## ▶️ How to Run

1. Open project in **IntelliJ**
2. Configure **database** in `application.properties`
3. Run:

```bash
mvn spring-boot:run

Server starts at:
  http://localhost:8080

Sample API Testing

Issue Book:
POST /issue?memberId=1&bookId=1

Return Book:
POST /return?recordId=1

Pay Fine:
POST /payFine?memberId=1&amount=50

