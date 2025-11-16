public class Main {
    public static void main(String[] args) {
        // Создание репозитория
        BookRepository repository = new BookRepository();

        // Добавление книг в репозиторий
        repository.addBook(new Book(1, "Мастер и Маргарита", "Михаил Булгаков", "АСТ", 2020, 480, 450.50, "твердый"));
        repository.addBook(new Book(2, "Преступление и наказание", "Федор Достоевский", "Эксмо", 2019, 672, 380.00, "твердый"));
        repository.addBook(new Book(3, "Война и мир", "Лев Толстой", "АСТ", 2018, 1500, 890.75, "твердый"));
        repository.addBook(new Book(4, "Идиот", "Федор Достоевский", "Эксмо", 2021, 640, 420.30, "мягкий"));
        repository.addBook(new Book(5, "Анна Каренина", "Лев Толстой", "Азбука", 2022, 864, 510.00, "твердый"));
        repository.addBook(new Book(6, "Собачье сердце", "Михаил Булгаков", "АСТ", 2017, 256, 290.90, "мягкий"));

        // Пример использования методов репозитория
        String targetAuthor = "Федор Достоевский";
        String targetPublisher = "АСТ";
        int targetYear = 2020;

        System.out.println("Книги автора '" + targetAuthor + "':");
        repository.getBooksByAuthor(targetAuthor).forEach(System.out::println);

        System.out.println("\nКниги издательства '" + targetPublisher + "':");
        repository.getBooksByPublisher(targetPublisher).forEach(System.out::println);

        System.out.println("\nКниги, выпущенные после " + targetYear + " года:");
        repository.getBooksPublishedAfterYear(targetYear).forEach(System.out::println);
    }
}