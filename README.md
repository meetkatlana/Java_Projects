# Java Projects

A collection of console-based Java projects built while learning Core Java. Each project is written from scratch, with the logic separated from the menu.

## Projects

### 1. Student Management System
Manage student records from a menu.
- Add, view, search, update and delete students
- Prevents duplicate ids
- Input validation for wrong input

**Concepts:** OOPs, `ArrayList`, encapsulation, exception handling

### 2. Bank Management System
A simple banking app.
- Create an account, deposit, withdraw, transfer and check balance
- Custom exception `InsufficientBalanceException` for low balance
- Blocks invalid amounts and transfers to the same account

**Concepts:** OOPs, encapsulation, custom exceptions, `ArrayList`

### 3. Library Management System
Track books and members.
- Add books and members, view all books
- Issue a book to a member, and return it
- A book already issued cannot be issued again

**Concepts:** `HashMap`, enum (`BookStatus`), OOPs, encapsulation

### 4. PizzaShop
Console app for ordering a pizza and getting the bill.
- Choose Veg or Non-Veg
- Choose size: Base or Deluxe
- Add extra cheese, extra toppings and a carry bag
- Prints the total bill

**Concepts:** inheritance (`Deluxe extends Pizza`), constructors with `super`, `protected` fields, method reuse

## Tech Used
- Java
- IntelliJ IDEA
- Git and GitHub

## How to Run
1. Clone the repository:
   ```
   git clone https://github.com/meetkatlana/Java_Projects.git
   ```
2. Open any project folder in IntelliJ IDEA.
3. Run the `Main` class.

## Author
meetkatlana
