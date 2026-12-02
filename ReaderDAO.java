import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReaderDAO {
    public List<Reader> getAllReaders() {
        List<Reader> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id_reader, fam, name, otchestvo, telefon FROM reader")) {
            while (rs.next()) {
                list.add(new Reader(
                        rs.getInt("id_reader"),
                        rs.getString("fam"),
                        rs.getString("name"),
                        rs.getString("otchestvo"),
                        rs.getString("telefon")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addReader(Reader r) {
        int nextId = 1;
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT MAX(id_reader) FROM reader")) {
            if (rs.next()) {
                nextId = rs.getInt(1) + 1;
            }
        } catch (SQLException e) { e.printStackTrace(); }

        String sql = "INSERT INTO reader (id_reader, fam, name, otchestvo, telefon) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nextId);
            ps.setString(2, r.getFam());
            ps.setString(3, r.getName());
            ps.setString(4, r.getOtchestvo());
            ps.setString(5, r.getTelefon());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}