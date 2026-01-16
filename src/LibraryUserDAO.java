import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryUserDAO {

    public void addUser(LibraryUser user) throws SQLException {
        String sql = "INSERT INTO library_users (name, email) VALUES (?, ?)";
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql);

        stmt.setString(1, user.getName());
        stmt.setString(2, user.getEmail());

        stmt.executeUpdate();
        conn.close();
    }

    public List<LibraryUser> getAllUsers() throws SQLException {
        List<LibraryUser> users = new ArrayList<>();
        String sql = "SELECT * FROM library_users";
        Connection conn = DatabaseConnection.getConnection();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);

        while (rs.next()) {
            users.add(new LibraryUser(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email")
            ));
        }
        conn.close();
        return users;
    }
}
