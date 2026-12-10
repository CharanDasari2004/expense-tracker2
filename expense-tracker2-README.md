# Expense Tracker (Java)

A menu-driven console application built in core Java to record and review personal expenses. Data is saved to a CSV file, so it is still there the next time you run the program.

## Features

- Add an expense with a date, category and amount
- View all saved expenses
- Calculate the total amount spent
- Automatic save to `expenses.csv` on exit and automatic load on start

## Concepts used

- Object-oriented design: an `Expense` model class (with `toCSV()` and `toString()`) and an `ExpenseTracker` class that holds the menu and logic
- Java Collections: expenses are kept in an `ArrayList<Expense>` while the program runs
- File I/O: `BufferedReader` / `BufferedWriter` for reading and writing the CSV file
- Console input handling with `Scanner`

## Project structure

```
ExpenseTrackerProject 2/
├── Expense.java          # Model: date, category, amount
└── ExpenseTracker.java   # Menu, add/view/total, CSV load and save
```

## How to run

Requires JDK 8 or later.

```bash
cd "ExpenseTrackerProject 2"
javac Expense.java ExpenseTracker.java
java ExpenseTracker
```

## Sample session

```
====== Expense Tracker ======
1. Add Expense
2. View All Expenses
3. Calculate Total Expenses
4. Exit
Enter choice: 1
Enter date (yyyy-mm-dd): 2025-06-10
Enter category (Food/Travel/Other): Food
Enter amount: 250
Expense added successfully!
```

## CSV format

Each line in `expenses.csv` is `date,category,amount`, for example:

```
2025-06-10,Food,250.0
```

## Built with AI assistance

This is a learning project. I took coding help from ChatGPT and Claude while building it, and I used it to understand Java concepts such as OOP, collections and file handling.

## Planned improvements

- Convert to a Spring Boot REST API with a database (JPA)
- Category-wise and monthly summaries
- Input validation and delete/update operations
- Unit tests with JUnit
