# Kutubxona boshqaruv tizimi (Java)

Bajardi: **Eshmamatov Jaloliddin**, DI-223 guruh

## Vazifalar
- `Book`, `Reader`, `Library` klasslari
- Kitoblar ro'yxatini boshqarish (qo'shish, o'chirish, qidirish, chiqarish)
- Kitob berish va qaytarish
- Kitob mavjudligini tekshirish
- Kitob va o'quvchi obyektlari o'rtasida ikki tomonlama bog'lanish
  (`Book.borrowedBy` -> `Reader`, `Reader.borrowedBooks` -> `Book`lar)

## Fayllar
| Fayl | Vazifasi |
|------|----------|
| `src/Book.java` | Kitob: ISBN, nomi, muallifi, yili, kimda ekani |
| `src/Reader.java` | O'quvchi: ism, telefon, undagi kitoblar (ko'pi bilan 3 ta) |
| `src/Library.java` | Kitoblar va o'quvchilarni boshqarish, berish/qaytarish |
| `src/Main.java` | Dasturni ishga tushirish (namuna amallar) |

## Ishga tushirish (Java 22+)
```
java src/Main.java
```

## Natija
![Natija](screenshots/Natija.png)
