import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {


    // Логин и пароль PostgreSQL
    private static final String USER = "postgres";
    private static final String PASSWORD = "Roma08roma0808";
    private static final String URL = "jdbc:postgresql://localhost:5432/library_db";

    /**
     * Метод возвращает подключение к базе данных
     * @return Connection объект JDBC
     * @throws SQLException если что-то пошло не так
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Явная регистрация драйвера
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL JDBC Driver not found. Add the JAR to project.", e);
        }

        // Возвращаем подключение к базе
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Тестовое подключение
     */
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnection.getConnection()) {
            if (conn != null) {
                System.out.println("Connected to PostgreSQL successfully!");
            } else {
                System.out.println("Failed to make connection!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


