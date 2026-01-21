import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        ArrayList<Book> books = new ArrayList<>();
        books.add(new Book("1984", "George Orwell", "111", 3));
        books.add(new Book("Harry Potter", "J.K. Rowling", "222", 2));

        for (Book book : books) {
            library.addBook(book);
        }

        ArrayList<Reader> readers = new ArrayList<>();
        readers.add(new Reader("Polina", 1));
        readers.add(new Reader("Bob", 2));

        for (Reader reader : readers) {
            library.registerReader(reader);
        }

        library.lendBook("111");
        library.lendBook("111");
        library.lendBook("111");
        library.lendBook("111");

        library.returnBook("111");

        library.removeBook("222");
        library.removeReader(2);
    }
}
