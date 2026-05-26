package com.smartenergy.database;

import com.smartenergy.model.Batiment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BatimentDAO {

    public void ajouter(Batiment b) {
        String sql = "INSERT INTO batiment (nom, type, adresse, superficie) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setString(1, b.getNom());
            ps.setString(2, b.getType());
            ps.setString(3, b.getAdresse());
            ps.setDouble(4, b.getSuperficie());
            ps.executeUpdate();
            System.out.println("Bâtiment ajouté : " + b.getNom());
        } catch (Exception e) {
            System.out.println("Erreur ajout bâtiment : " + e.getMessage());
        }
    }

    public void modifier(Batiment b) {
        String sql = "UPDATE batiment SET nom=?, type=?, adresse=?, superficie=? WHERE id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setString(1, b.getNom());
            ps.setString(2, b.getType());
            ps.setString(3, b.getAdresse());
            ps.setDouble(4, b.getSuperficie());
            ps.setInt(5, b.getId());
            ps.executeUpdate();
            System.out.println("Bâtiment modifié : " + b.getNom());
        } catch (Exception e) {
            System.out.println("Erreur modification : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        String sql = "DELETE FROM batiment WHERE id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Bâtiment supprimé id=" + id);
        } catch (Exception e) {
            System.out.println("Erreur suppression : " + e.getMessage());
        }
    }

    public List<Batiment> getTous() {
        List<Batiment> liste = new ArrayList<>();
        String sql = "SELECT * FROM batiment";
        try {
            Statement stmt = DatabaseManager.getConnection().createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Batiment b = new Batiment(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("type"),
                        rs.getString("adresse"),
                        rs.getDouble("superficie")
                );
                liste.add(b);
            }
        } catch (Exception e) {
            System.out.println("Erreur récupération : " + e.getMessage());
        }
        return liste;
    }

    public Batiment cloner(int id) {
        String sql = "SELECT * FROM batiment WHERE id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Batiment clone = new Batiment(
                        0,
                        rs.getString("nom") + " (copie)",
                        rs.getString("type"),
                        rs.getString("adresse"),
                        rs.getDouble("superficie")
                );
                ajouter(clone);
                System.out.println("Bâtiment cloné !");
                return clone;
            }
        } catch (Exception e) {
            System.out.println("Erreur clonage : " + e.getMessage());
        }
        return null;
    }
}
