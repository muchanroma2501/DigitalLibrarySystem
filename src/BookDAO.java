import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // Добавление книги в таблицу без дубликатов
    public static void addBook(Book book) {
        String checkSql = "SELECT COUNT(*) FROM books WHERE title = ? AND author = ?";
        String insertSql = "INSERT INTO books(title, author, year, available) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {

            // Проверка, есть ли уже такая книга
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, book.getTitle());
                checkStmt.setString(2, book.getAuthor());
                ResultSet rs = checkStmt.executeQuery();
                rs.next();
                if (rs.getInt(1) > 0) {
                    System.out.println("Book already exists: " + book.getTitle());
                    return; // книга уже есть, не добавляем
                }
            }

            // Если книги нет, добавляем
            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                pst.setString(1, book.getTitle());
                pst.setString(2, book.getAuthor());
                pst.setInt(3, book.getYear());
                pst.setBoolean(4, book.isAvailable());
                pst.executeUpdate();
                System.out.println("Book added: " + book.getTitle());
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Получение всех книг
    public static List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Book book = new Book(
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year"),
                        rs.getBoolean("available")
                );
                book.setId(rs.getInt("id"));
                books.add(book);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    // Удаление книги по ID (дополнительно)
    public static void deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, id);
            pst.executeUpdate();
            System.out.println("Book deleted with ID: " + id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

