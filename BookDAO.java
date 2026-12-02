import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {
    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id_book, condition_book, rack, pub_year, title FROM book")) {
            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id_book"),
                        rs.getString("condition_book"),
                        rs.getString("rack"),
                        rs.getInt("pub_year"),
                        rs.getString("title")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<Book> getAvailableBooks() { return getAllBooks(); }

    public boolean setCondition(int idBook, String condition) {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE book SET condition_book = ? WHERE id_book = ?")) {
            ps.setString(1, condition);
            ps.setInt(2, idBook);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean addBook(Book b) {
        int nextId = 1;
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT MAX(id_book) FROM book")) {
            if (rs.next()) nextId = rs.getInt(1) + 1;
        } catch (SQLException e) { e.printStackTrace(); }

        String sql = "INSERT INTO book (id_book, title, pub_year, rack, condition_book) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nextId);
            ps.setString(2, b.getTitle());
            ps.setInt(3, b.getPubYear());
            ps.setString(4, b.getRack());
            ps.setString(5, b.getConditionBook());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}