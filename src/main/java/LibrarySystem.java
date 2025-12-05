import java.util.*;


class Book {
    String inventoryNumber;
    String title;
    String genre;
    String author;
    int year;
    String publisher;
    String place;
    int pages;
    double price;

    Book(String inventoryNumber, String title, String genre, String author,
         int year, String publisher, String place, int pages, double price) {
        this.inventoryNumber = inventoryNumber;
        this.title = title;
        this.genre = genre;
        this.author = author;
        this.year = year;
        this.publisher = publisher;
        this.place = place;
        this.pages = pages;
        this.price = price;
    }
}


class Reader {
    String name;
    String address;
    String passport;

    Reader(String name, String address, String passport) {
        this.name = name;
        this.address = address;
        this.passport = passport;
    }
}


class BookLoan {
    Book book;
    Reader reader;
    String loanDate;
    String returnDate;

    BookLoan(Book book, Reader reader, String loanDate, String returnDate) {
        this.book = book;
        this.reader = reader;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }
}


public class LibrarySystem {
    static List<Book> books = new ArrayList<>();
    static List<Reader> readers = new ArrayList<>();
    static List<BookLoan> loans = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║    АИС 'ГОРОДСКАЯ БИБЛИОТЕКА'        ║");
        System.out.println("╚══════════════════════════════════════╝");


        addSampleData();

        while (true) {
            showMainMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1 -> manageBooks();
                case 2 -> manageReaders();
                case 3 -> manageLoans();
                case 4 -> generateReports();
                case 5 -> searchData();
                case 0 -> {
                    System.out.println("\nВыход из системы...");
                    return;
                }
                default -> System.out.println("⚠ Неверный выбор!");
            }
        }
    }


    static void showMainMenu() {
        System.out.println("\n═════════════ ГЛАВНОЕ МЕНЮ ═════════════");
        System.out.println("1. 📚 Управление книгами");
        System.out.println("2. 👥 Управление читателями");
        System.out.println("3. 📖 Управление выдачами");
        System.out.println("4. 📊 Формирование отчётов");
        System.out.println("5. 🔍 Поиск данных");
        System.out.println("0. 🚪 Выход");
        System.out.println("════════════════════════════════════════");
    }


    static void manageBooks() {
        while (true) {
            System.out.println("\n────── УПРАВЛЕНИЕ КНИГАМИ ──────");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Просмотреть все книги");
            System.out.println("3. Редактировать книгу");
            System.out.println("4. Удалить книгу");
            System.out.println("0. Назад");

            int choice = getIntInput("Выберите: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> showAllBooks();
                case 3 -> editBook();
                case 4 -> deleteBook();
                case 0 -> { return; }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    static void addBook() {
        System.out.println("\n────── ДОБАВЛЕНИЕ КНИГИ ──────");

        System.out.print("Инвентарный номер: ");
        String invNum = scanner.nextLine();

        System.out.print("Название: ");
        String title = scanner.nextLine();

        System.out.print("Жанр: ");
        String genre = scanner.nextLine();

        System.out.print("Автор: ");
        String author = scanner.nextLine();

        int year = getIntInput("Год издания: ");

        System.out.print("Издательство: ");
        String publisher = scanner.nextLine();

        System.out.print("Место издания: ");
        String place = scanner.nextLine();

        int pages = getIntInput("Количество страниц: ");

        System.out.print("Цена: ");
        double price = scanner.nextDouble();
        scanner.nextLine(); // очистка буфера

        books.add(new Book(invNum, title, genre, author, year, publisher, place, pages, price));
        System.out.println("✅ Книга добавлена!");
    }

    static void showAllBooks() {
        System.out.println("\n────── СПИСОК КНИГ (" + books.size() + ") ──────");
        if (books.isEmpty()) {
            System.out.println("Книг нет в базе");
            return;
        }

        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            System.out.println((i+1) + ". " + b.title + " | " + b.author +
                    " | Инв.№: " + b.inventoryNumber +
                    " | " + b.year + " год");
        }
    }


    static void manageReaders() {
        while (true) {
            System.out.println("\n────── УПРАВЛЕНИЕ ЧИТАТЕЛЯМИ ──────");
            System.out.println("1. Добавить читателя");
            System.out.println("2. Просмотреть всех читателей");
            System.out.println("3. Редактировать читателя");
            System.out.println("4. Удалить читателя");
            System.out.println("0. Назад");

            int choice = getIntInput("Выберите: ");
            switch (choice) {
                case 1 -> addReader();
                case 2 -> showAllReaders();
                case 3 -> editReader();
                case 4 -> deleteReader();
                case 0 -> { return; }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    static void addReader() {
        System.out.println("\n────── ДОБАВЛЕНИЕ ЧИТАТЕЛЯ ──────");

        System.out.print("ФИО: ");
        String name = scanner.nextLine();

        System.out.print("Адрес: ");
        String address = scanner.nextLine();

        System.out.print("Паспортные данные: ");
        String passport = scanner.nextLine();

        readers.add(new Reader(name, address, passport));
        System.out.println("✅ Читатель добавлен!");
    }


    static void generateReports() {
        System.out.println("\n────── ФОРМИРОВАНИЕ ОТЧЕТОВ ──────");
        System.out.println("1. Отчёт по книгам");
        System.out.println("2. Отчёт по читателям");
        System.out.println("3. Отчёт по выдачам");
        System.out.println("4. Общий отчёт");
        System.out.println("0. Назад");

        int choice = getIntInput("Выберите: ");
        switch (choice) {
            case 1 -> generateBooksReport();
            case 2 -> generateReadersReport();
            case 3 -> generateLoansReport();
            case 4 -> generateFullReport();
            case 0 -> { return; }
            default -> System.out.println("Неверный выбор!");
        }
    }

    static void generateFullReport() {
        System.out.println("\n══════════════ ОБЩИЙ ОТЧЕТ ══════════════");
        System.out.println("📚 КНИГИ: " + books.size() + " шт.");
        System.out.println("👥 ЧИТАТЕЛИ: " + readers.size() + " чел.");
        System.out.println("📖 ВЫДАЧИ: " + loans.size() + " шт.");

        System.out.println("\n--- Последние 5 книг ---");
        int limit = Math.min(5, books.size());
        for (int i = 0; i < limit; i++) {
            Book b = books.get(i);
            System.out.println("- " + b.title + " (" + b.author + ")");
        }

        System.out.println("\n--- Статистика ---");
        System.out.println("Средняя цена книги: " + calculateAveragePrice() + " руб.");
        System.out.println("Самый старый год издания: " + findOldestBookYear());
    }


    static int getIntInput(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Введите число: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // очистка буфера
        return value;
    }

    static double calculateAveragePrice() {
        if (books.isEmpty()) return 0;
        double sum = 0;
        for (Book b : books) sum += b.price;
        return sum / books.size();
    }

    static int findOldestBookYear() {
        if (books.isEmpty()) return 0;
        int oldest = books.get(0).year;
        for (Book b : books) {
            if (b.year < oldest) oldest = b.year;
        }
        return oldest;
    }

    static void addSampleData() {

        books.add(new Book("INV-001", "Мастер и Маргарита", "Роман", "Михаил Булгаков",
                1967, "Художественная литература", "Москва", 384, 450.50));
        books.add(new Book("INV-002", "Преступление и наказание", "Роман", "Фёдор Достоевский",
                1866, "Эксмо", "Санкт-Петербург", 672, 520.0));


        readers.add(new Reader("Иванов Иван Иванович", "ул. Ленина, 10", "4500 123456"));
        readers.add(new Reader("Петрова Мария Сергеевна", "пр. Мира, 25", "4501 654321"));

        System.out.println("✅ Загружено тестовых данных: ");
        System.out.println("   Книг: " + books.size());
        System.out.println("   Читателей: " + readers.size());
    }


    static void editBook() { System.out.println("Функция редактирования книги"); }
    static void deleteBook() { System.out.println("Функция удаления книги"); }
    static void showAllReaders() {
        System.out.println("\n────── СПИСОК ЧИТАТЕЛЕЙ (" + readers.size() + ") ──────");
        for (Reader r : readers) {
            System.out.println("- " + r.name + " | " + r.address);
        }
    }
    static void editReader() { System.out.println("Функция редактирования читателя"); }
    static void deleteReader() { System.out.println("Функция удаления читателя"); }
    static void manageLoans() { System.out.println("Модуль выдачи книг"); }
    static void searchData() { System.out.println("Модуль поиска"); }
    static void generateBooksReport() { System.out.println("Отчёт по книгам"); }
    static void generateReadersReport() { System.out.println("Отчёт по читателям"); }
    static void generateLoansReport() { System.out.println("Отчёт по выдачам"); }
}