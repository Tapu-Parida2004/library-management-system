# Library Management System (Java)

A console-based Library Management System built in **Core Java** — no frameworks, no database. Data is persisted to a local text file so records survive between runs.

## Features
- Add, view, search, issue, return, and remove books
- Data saved automatically to `library_data.txt` (created on first run)
- Custom exceptions for clean error handling (`BookNotFoundException`, `BookAlreadyIssuedException`)
- Fast lookups using a `HashMap<String, Book>` keyed by ISBN

## Concepts Demonstrated
- Object-Oriented Programming (encapsulation, classes, constructors)
- Collections (`HashMap`, `ArrayList`)
- Custom checked exceptions
- File I/O (`BufferedReader` / `BufferedWriter`)
- Menu-driven console application design

## Project Structure
```
LibraryManagementSystem/
├── README.md
└── src/
    ├── Book.java
    ├── BookAlreadyIssuedException.java
    ├── BookNotFoundException.java
    ├── Library.java
    └── Main.java
```

## How to Run

You need a JDK installed (Java 17+ recommended). Check with:
```bash
java -version
javac -version
```

From the project's `src/` folder:
```bash
javac *.java
java Main
```

The program will show a menu:
```
1. Add Book
2. View All Books
3. Search Book by Title
4. Issue Book
5. Return Book
6. Remove Book
7. Exit
```

## Pushing to GitHub

```bash
cd LibraryManagementSystem
git init
git add .
git commit -m "Initial commit: Library Management System"
git branch -M main
git remote add origin https://github.com/Tapu-Parida2004/library-management-system.git
git push -u origin main
```

## Notes
This project intentionally avoids external frameworks (Spring, JDBC, databases) — it's built with Core Java only.
