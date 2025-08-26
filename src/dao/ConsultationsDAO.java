package dao;

import model.Consultation;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultationDAO {

    // Ajouter une consultation
    public void ajouterConsultation(Consultation c) {
        String sql = "INSERT INTO consultation (date_consultation, motif, id_animal, id_veterinaire) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, new java.sql.Date(c.getDate_consultation().getTime()));
            stmt.setString(2, c.getMotif());
            stmt.setInt(3, c.getId_animal());
            stmt.setInt(4, c.getId_veterinaire());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Lister toutes les consultations
    public List<Consultation> getAllConsultations() {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultation";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Consultation c = new Consultation(
                        rs.getInt("id_consultation"),
                        rs.getDate("date_consultation"),
                        rs.getString("motif"),
                        rs.getInt("id_animal"),
                        rs.getInt("id_veterinaire")
                );
                consultations.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return consultations;
    }

    // Supprimer une consultation
    public void supprimerConsultation(int id) {
        String sql = "DELETE FROM consultation WHERE id_consultation=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

