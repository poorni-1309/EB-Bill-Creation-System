# EB Bill Creation System

A simple Java console-based application to generate electricity bills, calculate charges based on unit consumption, and maintain previous bill records.

## Features

- Generate electricity bills for multiple customers.
- Validate customer name, consumer number, and units.
- Calculate electricity charges using a sample slab-based tariff.
- Generate unique bill IDs automatically.
- Display the current bill date.
- Select payment status as Paid or Unpaid.
- Save bill records in a text file.
- View previously generated bills.
- Handle invalid menu inputs.

## Sample Tariff Calculation

| Units Consumed | Charges |
|---|---|
| First 100 units | Free |
| 101–200 units | ₹2 per unit above 100 |
| Above 200 units | ₹3 per unit above 200, plus ₹200 for the first 100 billable units |

**Note:** These are sample rates used for demonstration purposes only. They are not official electricity tariff rates.

## Technologies Used

- Java
- Java Scanner
- File Handling
- LocalDate

## How to Run

1. Clone or download this repository.
2. Open the project folder in VS Code or Command Prompt.
3. Compile the Java program:

```bash
javac Main.java
```

4. Run the application:

```bash
java Main
```

## File Storage

Bill records are saved in `EB_Bills.txt` in the program's working directory. Previous bills can be viewed through the main menu.

## Main Menu

1. Generate New Bill
2. View Previous Bills
3. Exit

## Author

Poornima P

**Project:** EB Bill Creation System
