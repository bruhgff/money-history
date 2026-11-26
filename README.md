# Expenses manager made in Java

The program records your expenses by category, value, date of entry and a short description of the item, to you keep
record of your expenses. It is also possible to consult a history of them, and remove individual items as you wish

## Features
- Record an expense by category, value, date of entry and description
- Show the records that you made with the actual date that you did the record
- Also, the records can be summed and show you both all total and total by a specific category
- Lets you remove some of the recorded expenses, as you wish

## Technical Highlights
- **Object-Oriented Programming (OOP):** The OOP was used to maintain each file with each responsible individuality;
- **BigDecimal:** BigDecimal was used to prevent eventual imprecision of results, since the program is related
  to money
- **try-catch:** Prevents program crashes on invalid user input (InputMismatchException) and handles business rule
  violations cleanly
- **Data Persistence:** The history of expenses is stored on a .csv file, which is read in "ExpenseStorage.java"
  using "java.io"

## Project Structure
- `Main.java`: The "Main.java", has the responsibility to collect user input and be the interface of the project
- `ExpenseManager.java`: Is responsible for receiving the inputs and process the data in private to retrieve to
"Main.java"
- `Expense.java`: Represents an expense that is recorded in "Main.java" and formats in a readable way, to be stored
  later in "ExpenseStorage.java"
- `ExpenseStorage.java`: Creates the storage file "expenses.csv" and reads it back, whenever the program executes

## Tech Stack
- Java: the project is made using JDK 27

## How to Run
1. Clone the repository:
   ```bash
   git clone https:[//github.com/bruhgff/money-history.git](https://github.com/bruhgff/money-history)
   ```
2. Open the project in IntelliJ IDEA (or your preferred Java IDE)
3. Run `Main.java` to start the console application
