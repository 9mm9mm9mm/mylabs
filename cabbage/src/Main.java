import java.util.ArrayList;
import java.util.List;

class Book {
    int id;
    String title;
    String author;
    String publisher;
    int year;
    int pages;
    double price;
    String binding;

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

public class Main {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        
        // Создаем массив объектов книг
        books.add(new Book(1, "Мастер и Маргарита", "Михаил Булгаков", "АСТ", 2020, 480, 450.50, "твердый"));
        books.add(new Book(2, "Преступление и наказание", "Федор Достоевский", "Эксмо", 2019, 672, 380.00, "твердый"));
        books.add(new Book(3, "Война и мир", "Лев Толстой", "АСТ", 2018, 1500, 890.75, "твердый"));
        books.add(new Book(4, "Идиот", "Федор Достоевский", "Эксмо", 2021, 640, 420.30, "мягкий"));
        books.add(new Book(5, "Анна Каренина", "Лев Толстой", "Азбука", 2022, 864, 510.00, "твердый"));
        books.add(new Book(6, "Собачье сердце", "Михаил Булгаков", "АСТ", 2017, 256, 290.90, "мягкий"));

        String targetAuthor = "Федор Достоевский";
        String targetPublisher = "АСТ";
        int targetYear = 2020;

        // a) список книг заданного автора
        System.out.println("Книги автора '" + targetAuthor + "':");
        System.out.println("==================================");
        for (Book book : books) {
            if (book.author.equalsIgnoreCase(targetAuthor)) {
                System.out.println(book);
            }
        }

        // b) список книг, выпущенных заданным издательством
        System.out.println("Книги издательства '" + targetPublisher + "':");
        System.out.println("==================================");
        for (Book book : books) {
            if (book.publisher.equalsIgnoreCase(targetPublisher)) {
                System.out.println(book);
            }
        }

        // c) список книг, выпущенных после заданного года
        System.out.println("Книги, выпущенные после " + targetYear + " года:");
        System.out.println("==================================");
        for (Book book : books) {
            if (book.year > targetYear) {
                System.out.println(book);
            }
        }
    }
}
