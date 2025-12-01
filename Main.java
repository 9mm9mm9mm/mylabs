import java.util.ArrayList;
import java.util.List;

/**
 * Класс Book представляет книгу с различными характеристиками.
 * Каждая книга имеет уникальный идентификатор и набор атрибутов.
 */
class Book {
    int id;                // Уникальный идентификатор книги
    String title;          // Название книги
    String author;         // Автор книги
    String publisher;      // Издательство
    int year;             // Год издания
    int pages;            // Количество страниц
    double price;         // Цена книги
    String binding;       // Тип переплета (твердый/мягкий)

    /**
     * Конструктор для создания объекта книги.
     *
     * @param id        уникальный идентификатор
     * @param title     название книги
     * @param author    автор книги
     * @param publisher издательство
     * @param year      год издания
     * @param pages     количество страниц
     * @param price     цена
     * @param binding   тип переплета
     */
    public Book(int id, String title, String author, String publisher, 
                int year, int pages, double price, String binding) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
        this.binding = binding;
    }

    /**
     * Возвращает строковое представление книги.
     *
     * @return форматированная строка с информацией о книге
     */
    @Override
    public String toString() {
        return String.format(
                "Книга #%d: \"%s\"\n" +
                "Автор: %s, Издательство: %s, Год: %d\n" +
                "Страниц: %d, Цена: %.2f руб., Переплет: %s\n",
                id, title, author, publisher, year, pages, price, binding
        );
    }
}

/**
 * Класс Library управляет коллекцией книг.
 * Предоставляет методы для добавления, удаления, изменения и поиска книг.
 */
class Library {
    private List<Book> books;  // Список книг в библиотеке
    
    /**
     * Конструктор создает новую библиотеку с пустым списком книг.
     */
    public Library() {
        this.books = new ArrayList<>();
    }
    
    /**
     * Конструктор создает библиотеку с начальным списком книг.
     *
     * @param initialBooks начальный список книг
     */
    public Library(List<Book> initialBooks) {
        this.books = new ArrayList<>(initialBooks);
    }
    
    /**
     * Добавляет новую книгу в библиотеку.
     *
     * @param book книга для добавления
     * @return true если книга успешно добавлена, false если книга с таким ID уже существует
     */
    public boolean addBook(Book book) {
        // Проверяем, нет ли уже книги с таким ID
        for (Book b : books) {
            if (b.id == book.id) {
                System.out.println("Ошибка: книга с ID " + book.id + " уже существует!");
                return false;
            }
        }
        books.add(book);
        System.out.println("Книга \"" + book.title + "\" успешно добавлена.");
        return true;
    }
    
    /**
     * Удаляет книгу по указанному ID.
     *
     * @param id идентификатор книги для удаления
     * @return true если книга найдена и удалена, false если книга не найдена
     */
    public boolean removeBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                Book removedBook = books.remove(i);
                System.out.println("Книга \"" + removedBook.title + "\" успешно удалена.");
                return true;
            }
        }
        System.out.println("Ошибка: книга с ID " + id + " не найдена.");
        return false;
    }
    
    /**
     * Обновляет информацию о книге с указанным ID.
     * Если параметр равен null, соответствующее поле не изменяется.
     *
     * @param id        идентификатор книги для изменения
     * @param title     новое название (null если не изменять)
     * @param author    новый автор (null если не изменять)
     * @param publisher новое издательство (null если не изменять)
     * @param year      новый год издания (0 если не изменять)
     * @param pages     новое количество страниц (0 если не изменять)
     * @param price     новая цена (0 если не изменять)
     * @param binding   новый тип переплета (null если не изменять)
     * @return true если книга найдена и обновлена, false если книга не найдена
     */
    public boolean updateBook(int id, String title, String author, String publisher,
                             int year, int pages, double price, String binding) {
        for (Book book : books) {
            if (book.id == id) {
                // Обновляем только те поля, которые не являются значениями по умолчанию
                if (title != null) book.title = title;
                if (author != null) book.author = author;
                if (publisher != null) book.publisher = publisher;
                if (year > 0) book.year = year;
                if (pages > 0) book.pages = pages;
                if (price > 0) book.price = price;
                if (binding != null) book.binding = binding;
                
                System.out.println("Книга #" + id + " успешно обновлена.");
                return true;
            }
        }
        System.out.println("Ошибка: книга с ID " + id + " не найдена.");
        return false;
    }
    
    /**
     * Ищет книги по указанному автору.
     *
     * @param author автор для поиска
     * @return список книг указанного автора
     */
    public List<Book> findBooksByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.author.equalsIgnoreCase(author)) {
                result.add(book);
            }
        }
        return result;
    }
    
    /**
     * Ищет книги по указанному издательству.
     *
     * @param publisher издательство для поиска
     * @return список книг указанного издательства
     */
    public List<Book> findBooksByPublisher(String publisher) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.publisher.equalsIgnoreCase(publisher)) {
                result.add(book);
            }
        }
        return result;
    }
    
    /**
     * Ищет книги, выпущенные после указанного года.
     *
     * @param year год для сравнения
     * @return список книг, выпущенных после указанного года
     */
    public List<Book> findBooksAfterYear(int year) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.year > year) {
                result.add(book);
            }
        }
        return result;
    }
    
    /**
     * Выводит все книги в библиотеке.
     */
    public void printAllBooks() {
        System.out.println("\n=== ВСЕ КНИГИ В БИБЛИОТЕКЕ ===");
        System.out.println("Всего книг: " + books.size());
        for (Book book : books) {
            System.out.println(book);
        }
    }
    
    /**
     * Возвращает общее количество книг в библиотеке.
     *
     * @return количество книг
     */
    public int getBookCount() {
        return books.size();
    }
}

/**
 * Главный класс приложения с демонстрацией работы библиотеки.
 */
public class Main {
    public static void main(String[] args) {
        // Создаем начальный список книг
        List<Book> initialBooks = new ArrayList<>();
        initialBooks.add(new Book(1, "Мастер и Маргарита", "Михаил Булгаков", "АСТ", 2020, 480, 450.50, "твердый"));
        initialBooks.add(new Book(2, "Преступление и наказание", "Федор Достоевский", "Эксмо", 2019, 672, 380.00, "твердый"));
        initialBooks.add(new Book(3, "Война и мир", "Лев Толстой", "АСТ", 2018, 1500, 890.75, "твердый"));
        initialBooks.add(new Book(4, "Идиот", "Федор Достоевский", "Эксмо", 2021, 640, 420.30, "мягкий"));
        
        // Создаем библиотеку с начальным списком книг
        Library library = new Library(initialBooks);
        
        // Добавляем еще книги с помощью метода addBook
        System.out.println("\n=== ДОБАВЛЕНИЕ НОВЫХ КНИГ ===");
        library.addBook(new Book(5, "Анна Каренина", "Лев Толстой", "Азбука", 2022, 864, 510.00, "твердый"));
        library.addBook(new Book(6, "Собачье сердце", "Михаил Булгаков", "АСТ", 2017, 256, 290.90, "мягкий"));
        
        // Пытаемся добавить книгу с существующим ID (должно вызвать ошибку)
        library.addBook(new Book(1, "Дубровский", "Александр Пушкин", "Эксмо", 2023, 200, 350.00, "твердый"));
        
        // Выводим все книги
        library.printAllBooks();
        
        // Демонстрация поиска книг
        String targetAuthor = "Федор Достоевский";
        String targetPublisher = "АСТ";
        int targetYear = 2020;
        
        System.out.println("\n=== ПОИСК КНИГ ПО АВТОРУ: '" + targetAuthor + "' ===");
        List<Book> authorBooks = library.findBooksByAuthor(targetAuthor);
        for (Book book : authorBooks) {
            System.out.println(book);
        }
        
        System.out.println("\n=== ПОИСК КНИГ ПО ИЗДАТЕЛЬСТВУ: '" + targetPublisher + "' ===");
        List<Book> publisherBooks = library.findBooksByPublisher(targetPublisher);
        for (Book book : publisherBooks) {
            System.out.println(book);
        }
        
        System.out.println("\n=== ПОИСК КНИГ ВЫПУЩЕННЫХ ПОСЛЕ " + targetYear + " ГОДА ===");
        List<Book> yearBooks = library.findBooksAfterYear(targetYear);
        for (Book book : yearBooks) {
            System.out.println(book);
        }
        
        // Демонстрация обновления книги
        System.out.println("\n=== ОБНОВЛЕНИЕ КНИГИ #4 ===");
        library.updateBook(4, null, null, "АСТ", 2022, 0, 450.50, "твердый");
        
        // Демонстрация удаления книги
        System.out.println("\n=== УДАЛЕНИЕ КНИГИ #2 ===");
        library.removeBook(2);
        
        // Пытаемся удалить несуществующую книгу
        System.out.println("\n=== ПОПЫТКА УДАЛЕНИЯ НЕСУЩЕСТВУЮЩЕЙ КНИГИ #99 ===");
        library.removeBook(99);
        
        // Выводим окончательный список книг
        System.out.println("\n=== ОКОНЧАТЕЛЬНЫЙ СПИСОК КНИГ ===");
        library.printAllBooks();
        
        // Добавляем еще одну книгу для демонстрации
        System.out.println("\n=== ДОБАВЛЕНИЕ ЕЩЕ ОДНОЙ КНИГИ ===");
        library.addBook(new Book(7, "Евгений Онегин", "Александр Пушкин", "Азбука", 2023, 320, 420.00, "твердый"));
        
        // Финальный вывод
        System.out.println("\n=== ФИНАЛЬНАЯ СТАТИСТИКА ===");
        System.out.println("Всего книг в библиотеке: " + library.getBookCount());
    }
}
