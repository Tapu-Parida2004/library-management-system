import java.io.*;
import java.util.*;

/**
 * Core logic of the system.
 * Demonstrates: Collections (HashMap for O(1) ISBN lookup),
 * File I/O (load/save so data survives between runs),
 * and custom exception handling.
 */
public class Library {
    // ISBN -> Book. HashMap chosen for fast lookup/add/remove by unique key.
    private final Map<String, Book> catalog = new HashMap<>();
    private final String dataFile;

    public Library(String dataFile) {
        this.dataFile = dataFile;
        loadFromFile();
    }

    public void addBook(Book book) {
        catalog.put(book.getIsbn(), book);
        saveToFile();
    }

    public Book findBook(String isbn) throws BookNotFoundException {
        Book book = catalog.get(isbn);
        if (book == null) {
            throw new BookNotFoundException(isbn);
        }
        return book;
    }

    public void issueBook(String isbn, String borrowerName)
            throws BookNotFoundException, BookAlreadyIssuedException {
        Book book = findBook(isbn); // may throw BookNotFoundException
        if (book.isIssued()) {
            throw new BookAlreadyIssuedException(book.getTitle());
        }
        book.issueTo(borrowerName);
        saveToFile();
    }

    public void returnBook(String isbn) throws BookNotFoundException {
        Book book = findBook(isbn);
        book.markReturned();
        saveToFile();
    }

    public boolean removeBook(String isbn) {
        boolean removed = catalog.remove(isbn) != null;
        if (removed) {
            saveToFile();
        }
        return removed;
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(catalog.values());
    }

    public List<Book> searchByTitle(String keyword) {
        List<Book> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();
        for (Book book : catalog.values()) {
            if (book.getTitle().toLowerCase().contains(lowerKeyword)) {
                results.add(book);
            }
        }
        return results;
    }

    // --- File persistence ---

    private void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(dataFile))) {
            for (Book book : catalog.values()) {
                writer.write(book.toFileLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Warning: could not save data to file. " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(dataFile);
        if (!file.exists()) {
            return; // first run, nothing to load yet
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    Book book = Book.fromFileLine(line);
                    catalog.put(book.getIsbn(), book);
                }
            }
        } catch (IOException e) {
            System.out.println("Warning: could not load existing data. Starting fresh. " + e.getMessage());
        }
    }
}
