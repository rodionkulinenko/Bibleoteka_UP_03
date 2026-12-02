import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorshipDAO {
    public List<Authorship> getAllAuthorship() {
        List<Authorship> list = new ArrayList<>();
        String sql = "SELECT a.id_authorship, b.title AS book_title, au.fam AS author_fam " +
                     "FROM authorship a " +
                     "JOIN book b ON a.id_book = b.id_book " +
                     "JOIN author au ON a.id_author = au.id_author";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Authorship(
                        rs.getInt("id_authorship"),
                        rs.getString("book_title"),
                        rs.getString("author_fam")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addAuthorship(int idBook, int idAuthor) {
        int nextId = 1;
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT MAX(id_authorship) FROM authorship")) {
            if (rs.next()) nextId = rs.getInt(1) + 1;
        } catch (SQLException e) { e.printStackTrace(); }

        String sql = "INSERT INTO authorship (id_authorship, id_book, id_author) VALUES (?, ?, ?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nextId);
            ps.setInt(2, idBook);
            ps.setInt(3, idAuthor);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}