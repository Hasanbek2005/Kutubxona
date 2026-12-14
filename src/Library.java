import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Library - kitoblar va o'quvchilarni boshqaradi.
 * Kitob berish/qaytarishda Book va Reader o'rtasidagi bog'lanishni o'rnatadi.
 */
public class Library {
    private final String name;
    private final Map<String, Book> books = new LinkedHashMap<>();
    private final List<Reader> readers = new ArrayList<>();
    private int nextReaderId = 1;

    public Library(String name) {
        this.name = name;
    }

    // ---------- Kitoblar ro'yxatini boshqarish ----------

    public void addBook(Book book) {
        if (books.containsKey(book.getIsbn())) {
            throw new IllegalArgumentException("Bu ISBN bilan kitob allaqachon bor: " + book.getIsbn());
        }
        books.put(book.getIsbn(), book);
    }

    public void removeBook(String isbn) {
        Book b = findBook(isbn);
        if (!b.isAvailable()) {
            throw new IllegalStateException("\"" + b.getTitle() + "\" o'quvchida, o'chirib bo'lmaydi");
        }
        books.remove(isbn);
        System.out.println("Kitob o'chirildi: " + b.getTitle());
    }

    public Book findBook(String isbn) {
        Book b = books.get(isbn);
        if (b == null) {
            throw new IllegalArgumentException("Kitob topilmadi: " + isbn);
        }
        return b;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public void printBooks() {
        System.out.println();
        System.out.println("============ " + name + " - KITOBLAR RO'YXATI ============");
        for (Book b : books.values()) {
            System.out.println(b);
        }
    }

    // ---------- O'quvchilar ----------

    public Reader addReader(String name, String phone) {
        Reader r = new Reader(nextReaderId++, name, phone);
        readers.add(r);
        return r;
    }

    public void printReaders() {
        System.out.println();
        System.out.println("============ O'QUVCHILAR ============");
        for (Reader r : readers) {
            System.out.println(r);
        }
    }

    // ---------- Kitob mavjudligini tekshirish ----------

    public boolean isAvailable(String isbn) {
        return findBook(isbn).isAvailable();
    }

    public void printAvailability(String isbn) {
        Book b = findBook(isbn);
        if (b.isAvailable()) {
            System.out.println("\"" + b.getTitle() + "\" - mavjud, olish mumkin");
        } else {
            System.out.println("\"" + b.getTitle() + "\" - mavjud emas, hozir "
                    + b.getBorrowedBy().getName() + " da");
        }
    }

    // ---------- Kitob berish va qaytarish ----------

    public void lendBook(String isbn, Reader reader) {
        Book b = findBook(isbn);
        if (!b.isAvailable()) {
            throw new IllegalStateException("\"" + b.getTitle() + "\" allaqachon "
                    + b.getBorrowedBy().getName() + " ga berilgan");
        }
        if (!reader.canBorrow()) {
            throw new IllegalStateException(reader.getName() + " da " + Reader.MAX_BOOKS
                    + " ta kitob bor, avval qaytarishi kerak");
        }
        // Ikki tomonlama bog'lanish: kitob -> o'quvchi va o'quvchi -> kitob
        b.setBorrowedBy(reader);
        reader.addBook(b);
        System.out.println("Berildi:      \"" + b.getTitle() + "\" -> " + reader.getName());
    }

    public void returnBook(String isbn, Reader reader) {
        Book b = findBook(isbn);
        if (b.getBorrowedBy() != reader) {
            throw new IllegalStateException(reader.getName() + " da \"" + b.getTitle() + "\" kitobi yo'q");
        }
        // Bog'lanishni uzish
        b.setBorrowedBy(null);
        reader.removeBook(b);
        System.out.println("Qaytarildi:   \"" + b.getTitle() + "\" <- " + reader.getName());
    }
}
