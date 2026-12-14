/**
 * Kutubxona boshqaruv tizimi
 *  - Book, Reader, Library klasslari
 *  - Kitoblar ro'yxatini boshqarish
 *  - Kitob berish va qaytarish
 *  - Kitob mavjudligini tekshirish
 *  - Kitob va o'quvchi obyektlari o'rtasida bog'lanish
 *
 * Bajardi: Eshmamatov Jaloliddin, DI-223 guruh
 */
public class Main {
    public static void main(String[] args) {
        Library library = new Library("MARKAZIY KUTUBXONA");

        // 1. Kitoblarni qo'shish
        library.addBook(new Book("B001", "O'tkan kunlar", "Abdulla Qodiriy", 1926));
        library.addBook(new Book("B002", "Mehrobdan chayon", "Abdulla Qodiriy", 1929));
        library.addBook(new Book("B003", "Kecha va kunduz", "Cho'lpon", 1936));
        library.addBook(new Book("B004", "Sariq devni minib", "Xudoyberdi To'xtaboyev", 1968));
        library.addBook(new Book("B005", "Ikki eshik orasi", "O'tkir Hoshimov", 1986));
        library.addBook(new Book("B006", "Dunyoning ishlari", "O'tkir Hoshimov", 1982));
        library.printBooks();

        // 2. O'quvchilarni ro'yxatga olish
        Reader ali = library.addReader("Ali Valiyev", "+998 90 123 45 67");
        Reader nodira = library.addReader("Nodira Karimova", "+998 91 234 56 78");
        library.printReaders();

        // 3. Kitob berish
        System.out.println();
        library.lendBook("B001", ali);
        library.lendBook("B003", ali);
        library.lendBook("B005", ali);
        library.lendBook("B002", nodira);

        // 4. Mavjudlikni tekshirish
        System.out.println();
        library.printAvailability("B001");
        library.printAvailability("B004");

        // 5. Xatolar: band kitob, limit, yo'q kitob
        System.out.println();
        try {
            library.lendBook("B001", nodira);
        } catch (IllegalStateException e) {
            System.out.println("Xato: " + e.getMessage());
        }
        try {
            library.lendBook("B006", ali);
        } catch (IllegalStateException e) {
            System.out.println("Xato: " + e.getMessage());
        }
        try {
            library.findBook("B999");
        } catch (IllegalArgumentException e) {
            System.out.println("Xato: " + e.getMessage());
        }

        // 6. Kitobni qaytarish va qayta berish
        System.out.println();
        library.returnBook("B001", ali);
        library.lendBook("B001", nodira);
        try {
            library.returnBook("B002", ali);
        } catch (IllegalStateException e) {
            System.out.println("Xato: " + e.getMessage());
        }

        // 7. Bog'lanishni ko'rsatish: o'quvchidagi kitoblar va kitob kimda
        System.out.println();
        ali.printBooks();
        nodira.printBooks();
        System.out.println("\"O'tkan kunlar\" hozir: " + library.findBook("B001").getBorrowedBy().getName() + " da");

        // 8. Muallif bo'yicha qidirish va kitobni o'chirish
        System.out.println();
        System.out.println("O'tkir Hoshimov kitoblari:");
        for (Book b : library.searchByAuthor("Hoshimov")) {
            System.out.println("   " + b);
        }
        library.removeBook("B004");

        library.printBooks();
        library.printReaders();
    }
}
