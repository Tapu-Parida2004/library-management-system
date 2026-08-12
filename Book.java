/**
 * Represents a single book in the library.
 * Demonstrates encapsulation: fields are private, accessed via getters/setters.
 */
public class Book {
    private String isbn;
    private String title;
    private String author;
    private boolean isIssued;
    private String issuedTo; // name of the borrower, empty if not issued

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isIssued = false;
        this.issuedTo = "";
    }

    // Getters
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public String getIssuedTo() {
        return issuedTo;
    }

    // Setters / state changes
    public void issueTo(String borrowerName) {
        this.isIssued = true;
        this.issuedTo = borrowerName;
    }

    public void markReturned() {
        this.isIssued = false;
        this.issuedTo = "";
    }

    /**
     * Serializes this book into a single line of text for file storage.
     * Format: isbn|title|author|isIssued|issuedTo
     */
    public String toFileLine() {
        return isbn + "|" + title + "|" + author + "|" + isIssued + "|" + issuedTo;
    }

    /**
     * Rebuilds a Book object from a stored line of text.
     */
    public static Book fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        Book book = new Book(parts[0], parts[1], parts[2]);
        boolean issued = Boolean.parseBoolean(parts[3]);
        if (issued) {
            book.issueTo(parts[4]);
        }
        return book;
    }

    @Override
    public String toString() {
        String status = isIssued ? "Issued to " + issuedTo : "Available";
        return String.format("ISBN: %-14s | %-30s | %-20s | %s", isbn, title, author, status);
    }
}
