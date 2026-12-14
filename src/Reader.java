import java.util.ArrayList;
import java.util.List;

/**
 * Reader - kutubxona o'quvchisi.
 * O'quvchi o'zidagi kitoblar ro'yxatini biladi - bog'lanishning ikkinchi tomoni.
 */
public class Reader {
    public static final int MAX_BOOKS = 3;   // bir vaqtda ko'pi bilan 3 ta kitob

    private final int id;
    private final String name;
    private final String phone;
    private final List<Book> borrowedBooks = new ArrayList<>();

    public Reader(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public List<Book> getBorrowedBooks() { return borrowedBooks; }

    public boolean canBorrow() {
        return borrowedBooks.size() < MAX_BOOKS;
    }

    void addBook(Book book) {
        borrowedBooks.add(book);
    }

    void removeBook(Book book) {
        borrowedBooks.remove(book);
    }

    public void printBooks() {
        System.out.println(name + " (#" + id + ") dagi kitoblar: " + borrowedBooks.size() + " ta");
        for (Book b : borrowedBooks) {
            System.out.println("   - " + b.getTitle() + " (" + b.getAuthor() + ")");
        }
    }

    @Override
    public String toString() {
        return String.format("#%d %-18s tel: %s, kitoblar: %d/%d",
                id, name, phone, borrowedBooks.size(), MAX_BOOKS);
    }
}
