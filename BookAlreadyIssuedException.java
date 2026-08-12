/**
 * Custom checked exception thrown when trying to issue a book
 * that is already checked out by someone else.
 */
public class BookAlreadyIssuedException extends Exception {
    public BookAlreadyIssuedException(String title) {
        super("Book \"" + title + "\" is already issued and not available right now.");
    }
}
