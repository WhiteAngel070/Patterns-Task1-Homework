import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<Reader> readers = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Добавлена книга: " + book);
    }

    public void removeBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));
        System.out.println("Книга с ISBN " + isbn + " удалена");
    }

    public void registerReader(Reader reader) {
        readers.add(reader);
        System.out.println("Зарегистрирован читатель: " + reader);
    }

    public void removeReader(int readerId) {
        readers.removeIf(reader -> reader.getReaderId() == readerId);
        System.out.println("Читатель с ID " + readerId + " удалён");
    }

    public void lendBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn) && book.getCopies() > 0) {
                book.decreaseCopies();
                System.out.println("Книга выдана: " + book);
                return;
            }
        }
        System.out.println("Книга недоступна для выдачи");
    }

    public void returnBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                book.increaseCopies();
                System.out.println("Книга возвращена: " + book);
                return;
            }
        }
        System.out.println("Книга не найдена в библиотеке");
    }
}
