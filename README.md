# 📚 Digital Library System

A robust and scalable library management system built with **Java** and **PostgreSQL**.  
This project applies **Object-Oriented Programming (OOP)** principles to handle real-world library operations efficiently.

---

## 📝 Description

The **Digital Library System** allows you to:

- Manage a catalog of books
- Track user activities
- Handle borrowing and returning processes
- Maintain clean code and modular architecture for easy maintainability

---

## 🚀 Key Features

* **Book Management:** Add, update, and delete book records (Title, Author, Year, Availability)  
* **Duplicate Prevention:** System prevents adding the same book twice  
* **Search and Display:** List all books stored in the database  
* **Database Integration:** Fully connected to PostgreSQL for persistent storage  
* **Extensible Design:** Modular classes (`Book`, `LibraryUser`, `Library`) ready for future enhancements  

---

## 🏗 OOP Principles Applied

* **Encapsulation:** Fields are private and accessed via getters/setters  
* **Inheritance:** Base classes can be extended for new entities  
* **Polymorphism:** Methods can be overridden to modify behavior  
* **Abstraction:** Database operations are hidden behind DAO classes (`BookDAO`)  

---

## 🛠 Tech Stack

* **Language:** Java 25  
* **Database:** PostgreSQL  
* **Tools:** IntelliJ IDEA, pgAdmin  
* **Version Control:** Git & GitHub  

---

## 📂 Project Structure

```text
DigitalLibrarySystem/
├── src/
│   ├── Main.java             # Entry point for running the program
│   ├── Book.java             # Book entity class
│   ├── BookDAO.java          # Data Access Object for books
│   └── DatabaseConnection.java # Handles DB connection
├── sql/
│   └── create_books_table.sql # Script to create 'books' table and sample data
├── .idea/                     # IntelliJ project files
└── README.md                  # Project documentation
