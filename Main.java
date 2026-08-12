import java.util.List;
import java.util.Scanner;

/**
 * Entry point: menu-driven console interface for the Library Management System.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library("library_data.txt");

    public static void main(String[] args) {
        System.out.println("=== Library Management System ===");
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addBook();
                case "2" -> viewAllBooks();
                case "3" -> searchBooks();
                case "4" -> issueBook();
                case "5" -> returnBook();
                case "6" -> removeBook();
                case "7" -> {
                    running = false;
                    System.out.println("Goodbye!");
                }
                default -> System.out.println("Invalid option. Please choose 1-7.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book by Title");
        System.out.println("4. Issue Book");
        System.out.println("5. Return Book");
        System.out.println("6. Remove Book");
        System.out.println("7. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addBook() {
        System.out.print("Enter ISBN: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Enter Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter Author: ");
        String author = scanner.nextLine().trim();

        if (isbn.isEmpty() || title.isEmpty()) {
            System.out.println("ISBN and Title cannot be empty.");
            return;
        }

        library.addBook(new Book(isbn, title, author));
        System.out.println("Book added successfully.");
    }

    private static void viewAllBooks() {
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void searchBooks() {
        System.out.print("Enter title keyword: ");
        String keyword = scanner.nextLine().trim();
        List<Book> results = library.searchByTitle(keyword);
        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            for (Book book : results) {
                System.out.println(book);
            }
        }
    }

    private static void issueBook() {
        System.out.print("Enter ISBN to issue: ");
        String isbn = scanner.nextLine().trim();
        System.out.print("Enter borrower name: ");
        String borrower = scanner.nextLine().trim();

        try {
            library.issueBook(isbn, borrower);
            System.out.println("Book issued to " + borrower + ".");
        } catch (BookNotFoundException | BookAlreadyIssuedException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        System.out.print("Enter ISBN to return: ");
        String isbn = scanner.nextLine().trim();

        try {
            library.returnBook(isbn);
            System.out.println("Book marked as returned.");
        } catch (BookNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void removeBook() {
        System.out.print("Enter ISBN to remove: ");
        String isbn = scanner.nextLine().trim();
        boolean removed = library.removeBook(isbn);
        System.out.println(removed ? "Book removed." : "No book found with that ISBN.");
    }
}
