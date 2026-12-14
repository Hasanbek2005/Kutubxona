/**
 * Book - kutubxonadagi kitob.
 * Kitob kimda ekanini (Reader) biladi - bog'lanishning bir tomoni.
 */
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private Reader borrowedBy;   // null bo'lsa - kitob javonda

    public Book(String isbn, String title, String author, int year) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    public Reader getBorrowedBy() { return borrowedBy; }

    /** Kitob mavjudmi (hech kimga berilmaganmi)? */
    public boolean isAvailable() {
        return borrowedBy == null;
    }

    void setBorrowedBy(Reader reader) {
        this.borrowedBy = reader;
    }

    @Override
    public String toString() {
        String status = isAvailable() ? "mavjud" : "berilgan -> " + borrowedBy.getName();
        return String.format("%-6s %-20s %-24s %d  [%s]", isbn, title, author, year, status);
    }
}
