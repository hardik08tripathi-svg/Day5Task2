# Library Management System
Java 17 + Maven console app to list, borrow and return books and DVDs.

## Run in IntelliJ
1. File > Open > select this folder (IntelliJ imports `pom.xml`).
2. Set the project SDK to JDK 17 or newer.
3. Run `Main.java`. Run `LibraryTest.java` for tests, or `mvn test`.

## Git tracking
    git init
    git add .
    git commit -m "Day 5 Task 2: OOP hierarchy"

## Design notes
- Encapsulation: item fields are private; state changes only through `borrow` and `giveBack`.
- Inheritance: `Book` and `Dvd` extend `LibraryItem`.
- Polymorphism: each type defines its own `loanDays()`.
- Interface: `Borrowable` defines the lending contract.
- Input checks: blank values, duplicate or unknown IDs, invalid choices, double borrow or return.
- Errors: caught in the menu loop so the app keeps running; logged to `library.log`.
- Limitation: data is in memory and resets on exit.
