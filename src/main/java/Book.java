import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Book {

    private final IntegerProperty bookId;
    private final StringProperty title;
    private final StringProperty isbn;
    private final IntegerProperty publicationYear;
    private final IntegerProperty quantity;
    private final StringProperty bookLink;


    // ==================================================
    // CONSTRUCTOR
    // ==================================================

    public Book(
            int bookId,
            String title,
            String isbn,
            int publicationYear,
            int quantity
    ) {
        this(
                bookId,
                title,
                isbn,
                publicationYear,
                quantity,
                ""
        );
    }


    // ==================================================
    // CONSTRUCTOR WITH BOOK LINK
    // ==================================================

    public Book(
            int bookId,
            String title,
            String isbn,
            int publicationYear,
            int quantity,
            String bookLink
    ) {
        this.bookId =
                new SimpleIntegerProperty(bookId);

        this.title =
                new SimpleStringProperty(title);

        this.isbn =
                new SimpleStringProperty(isbn);

        this.publicationYear =
                new SimpleIntegerProperty(publicationYear);

        this.quantity =
                new SimpleIntegerProperty(quantity);

        this.bookLink =
                new SimpleStringProperty(
                        bookLink == null ? "" : bookLink
                );
    }


    // ==================================================
    // BOOK ID
    // ==================================================

    public int getBookId() {
        return bookId.get();
    }

    public IntegerProperty bookIdProperty() {
        return bookId;
    }


    // ==================================================
    // TITLE
    // ==================================================

    public String getTitle() {
        return title.get();
    }

    public void setTitle(String title) {
        this.title.set(title);
    }

    public StringProperty titleProperty() {
        return title;
    }


    // ==================================================
    // ISBN
    // ==================================================

    public String getIsbn() {
        return isbn.get();
    }

    public void setIsbn(String isbn) {
        this.isbn.set(isbn);
    }

    public StringProperty isbnProperty() {
        return isbn;
    }


    // ==================================================
    // PUBLICATION YEAR
    // ==================================================

    public int getPublicationYear() {
        return publicationYear.get();
    }

    public void setPublicationYear(int year) {
        this.publicationYear.set(year);
    }

    public IntegerProperty publicationYearProperty() {
        return publicationYear;
    }


    // ==================================================
    // QUANTITY
    // ==================================================

    public int getQuantity() {
        return quantity.get();
    }

    public void setQuantity(int quantity) {
        this.quantity.set(quantity);
    }

    public IntegerProperty quantityProperty() {
        return quantity;
    }


    // ==================================================
    // BOOK LINK
    // ==================================================

    public String getBookLink() {
        return bookLink.get();
    }

    public void setBookLink(String bookLink) {
        this.bookLink.set(
                bookLink == null ? "" : bookLink
        );
    }

    public StringProperty bookLinkProperty() {
        return bookLink;
    }
}