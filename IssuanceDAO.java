import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IssuanceDAO {
    
    public List<Issuance> getAllIssuance() {
        List<Issuance> list = new ArrayList<>();
        String sql = "SELECT v.id_issuance, b.title AS book_title, s.fam AS sotr_fam, r.fam AS reader_fam, v.date_issue, v.date_return " +
                     "FROM issuance v " +
                     "JOIN book b ON v.id_book = b.id_book " +
                     "JOIN sotr s ON v.id_sotr = s.id_sotr " +
                     "JOIN reader r ON v.id_reader = r.id_reader " +
                     "ORDER BY v.id_issuance DESC";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Date ret = rs.getDate("date_return");
                list.add(new Issuance(
                        rs.getInt("id_issuance"),
                        rs.getString("book_title"),
                        rs.getString("sotr_fam"),
                        rs.getString("reader_fam"),
                        String.valueOf(rs.getDate("date_issue")),
                        ret == null ? "" : ret.toString()));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addIssuance(int idBook, int idSotr, int idReader, String dateIssue) {

        int nextId = 1;
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT MAX(id_issuance) FROM issuance")) {
            if (rs.next()) {
                nextId = rs.getInt(1) + 1;
            }
        } catch (SQLException e) { e.printStackTrace(); }

        String sql = "INSERT INTO issuance (id_issuance, id_book, id_sotr, id_reader, date_issue, date_return) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nextId);
            ps.setInt(2, idBook);
            ps.setInt(3, idSotr);
            ps.setInt(4, idReader);
            ps.setDate(5, Date.valueOf(dateIssue));
            ps.setDate(6, Date.valueOf(dateIssue)); 
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean returnBook(int idIssuance, String dateReturn) {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE issuance SET date_return = ? WHERE id_issuance = ?")) {
            ps.setDate(1, Date.valueOf(dateReturn));
            ps.setInt(2, idIssuance);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public int getBookIdByIssuance(int idIssuance) {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT id_book FROM issuance WHERE id_issuance = ?")) {
            ps.setInt(1, idIssuance);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("id_book");
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return -1;
    }
}