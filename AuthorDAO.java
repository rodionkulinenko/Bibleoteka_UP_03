import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {
    public List<Author> getAllAuthors() {
        List<Author> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id_author, name, fam, otchestvo, date_birth FROM author")) {
            while (rs.next()) {
                list.add(new Author(
                        rs.getInt("id_author"),
                        rs.getString("name"),
                        rs.getString("fam"),
                        rs.getString("otchestvo"),
                        rs.getDate("date_birth")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addAuthor(Author a) {
        int nextId = 1;
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT MAX(id_author) FROM author")) {
            if (rs.next()) nextId = rs.getInt(1) + 1;
        } catch (SQLException e) { e.printStackTrace(); }

        String sql = "INSERT INTO author (id_author, name, fam, otchestvo, date_birth) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nextId);
            ps.setString(2, a.getName());
            ps.setString(3, a.getFam());
            ps.setString(4, a.getOtchestvo());
            ps.setDate(5, a.getDateBirth());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}