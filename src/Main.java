import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Добавляем книги
        BookDAO.addBook(new Book("1984", "George Orwell", 1949, true));
        BookDAO.addBook(new Book("Clean Code", "Robert Martin", 2008, true));

        // Выводим все книги
        List<Book> books = BookDAO.getAllBooks();
        for (Book b : books) {
            System.out.println(b.getTitle() + " - " + b.getAuthor());
        }
    }
}
