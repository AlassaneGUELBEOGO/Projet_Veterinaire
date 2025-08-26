package dao;

import model.Animal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO {

    // Ajouter un animal
    public void ajouterAnimal(Animal a) {
        String sql = "INSERT INTO animal (nom, espece, race, date_naissance, id_proprietaire) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, a.getNom());
            stmt.setString(2, a.getEspece());
            stmt.setString(3, a.getRace());
            stmt.setDate(4, new java.sql.Date(a.getDate_naissance().getTime()));
            stmt.setInt(5, a.getId_proprietaire());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Lister tous les animaux
    public List<Animal> getAllAnimaux() {
        List<Animal> animaux = new ArrayList<>();
        String sql = "SELECT * FROM animal";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Animal a = new Animal(
                        rs.getInt("id_animal"),
                        rs.getString("nom"),
                        rs.getString("espece"),
                        rs.getString("race"),
                        rs.getDate("date_naissance"),
                        rs.getInt("id_proprietaire")
                );
                animaux.add(a);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return animaux;
    }

    // Supprimer un animal
    public void supprimerAnimal(int id) {
        String sql = "DELETE FROM animal WHERE id_animal=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
