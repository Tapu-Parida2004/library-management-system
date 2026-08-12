/**
 * Custom checked exception thrown when a lookup by ISBN fails.
 * Demonstrates custom exception handling, not just relying on built-in exceptions.
 */
public class BookNotFoundException extends Exception {
    public BookNotFoundException(String isbn) {
        super("No book found with ISBN: " + isbn);
    }
}
