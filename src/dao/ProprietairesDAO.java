package dao;

import model.Proprietaire;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProprietaireDAO {

    public void ajouterProprietaire(Proprietaire p) {
        String sql = "INSERT INTO proprietaire (nom, prenom, telephone, adresse) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNom());
            stmt.setString(2, p.getPrenom());
            stmt.setString(3, p.getTelephone());
            stmt.setString(4, p.getAdresse());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Proprietaire> getAllProprietaires() {
        List<Proprietaire> proprietaires = new ArrayList<>();
        String sql = "SELECT * FROM proprietaire";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Proprietaire p = new Proprietaire(
                        rs.getInt("id_proprietaire"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("telephone"),
                        rs.getString("adresse")
                );
                proprietaires.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return proprietaires;
    }
}





























/*package dao;

import Model.Proprietaire;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProprietairesDAO {

    public void ajouterProprietaires(Proprietaires p) {
        String sql = "INSERT INTO proprietaire (nom, prenom, telephone, adresse) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getNom());
            stmt.setString(2, p.getPrenom());
            stmt.setString(3, p.getTelephone());
            stmt.setString(4, p.getAdresse());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Proprietaires> getAllProprietaires() {
        List<Proprietaire> proprietaires = new ArrayList<>();
        String sql = "SELECT * FROM proprietaire";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Proprietaires p = new Proprietaires(
                        rs.getInt("id_proprietaire"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("telephone"),
                        rs.getString("adresse")
                );
                proprietaires.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return proprietaires;
    }
 }*/
