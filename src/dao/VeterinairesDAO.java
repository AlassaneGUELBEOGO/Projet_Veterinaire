package dao;

import model.Veterinaire;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VeterinaireDAO {

    // Ajouter un vétérinaire
    public void ajouterVeterinaire(Veterinaire v) {
        String sql = "INSERT INTO veterinaire (nom, prenom, specialite) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, v.getNom());
            stmt.setString(2, v.getPrenom());
            stmt.setString(3, v.getSpecialite());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Lister tous les vétérinaires
    public List<Veterinaire> getAllVeterinaires() {
        List<Veterinaire> veterinaires = new ArrayList<>();
        String sql = "SELECT * FROM veterinaire";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Veterinaire v = new Veterinaire(
                        rs.getInt("id_veterinaire"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("specialite")
                );
                veterinaires.add(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return veterinaires;
    }

    // Supprimer un vétérinaire
    public void supprimerVeterinaire(int id) {
        String sql = "DELETE FROM veterinaire WHERE id_veterinaire=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
