# Library Management System (Java OOP)

A console-based Library Management System built in Java using Object-Oriented Programming principles.

## Features
- Add and list books with copy availability tracking
- Search books by title, author, or ISBN
- Register library members
- Borrow and return books with automatic due-date calculation (`14` days)
- View per-member borrow history

## Project Structure
- `Book.java` — Encapsulates book metadata and available copy counts
- `Member.java` — Tracks member details and currently borrowed book IDs
- `BorrowRecord.java` — Models individual borrow/return transactions and due dates
- `Library.java` — Core service managing inventory, members, and loan records
- `Main.java` — Interactive CLI menu

## Run Locally
```bash
javac *.java
java Main
```
