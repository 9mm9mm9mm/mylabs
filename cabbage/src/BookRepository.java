import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Класс-репозиторий для управления коллекцией книг
class BookRepository {
    private List<Book> books = new ArrayList<>();

    // Добавление книги
    public void addBook(Book book) {
        books.add(book);
    }

    // Удаление книги по ID
    public void removeBook(int id) {
        books.removeIf(book -> book.getId() == id);
    }

    // Обновление данных книги
    public void updateBook(int id, Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId() == id) {
                books.set(i, updatedBook);
                return;
            }
        }
    }

    // Получение всех книг
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    // Поиск книг по автору
    public List<Book> getBooksByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    // Поиск книг по издательству
    public List<Book> getBooksByPublisher(String publisher) {
        return books.stream()
                .filter(book -> book.getPublisher().equalsIgnoreCase(publisher))
                .collect(Collectors.toList());
    }

    // Поиск книг выпущенных после указанного года
    public List<Book> getBooksPublishedAfterYear(int year) {
        return books.stream()
                .filter(book -> book.getYear() > year)
                .collect(Collectors.toList());
    }
}