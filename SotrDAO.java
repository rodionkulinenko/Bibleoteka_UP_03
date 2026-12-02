import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SotrDAO {
    public List<Sotr> getAllSotrudniki() {
        List<Sotr> list = new ArrayList<>();
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id_sotr, fam, name, otchestvo, telefon FROM sotr")) {
            while (rs.next()) {
                list.add(new Sotr(
                        rs.getInt("id_sotr"),
                        rs.getString("fam"),
                        rs.getString("name"),
                        rs.getString("otchestvo"),
                        rs.getString("telefon")));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addSotr(Sotr s) {
        int nextId = 1;
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT MAX(id_sotr) FROM sotr")) {
            if (rs.next()) {
                nextId = rs.getInt(1) + 1;
            }
        } catch (SQLException e) { e.printStackTrace(); }

        String sql = "INSERT INTO sotr (id_sotr, fam, name, otchestvo, telefon) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, nextId);
            ps.setString(2, s.getFam());
            ps.setString(3, s.getName());
            ps.setString(4, s.getOtchestvo());
            ps.setString(5, s.getTelefon());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}