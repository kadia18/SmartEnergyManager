package com.smartenergy.database;

import com.smartenergy.model.Consommation;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ConsommationDAO {

    public void ajouter(Consommation c) {
        String sql = "INSERT INTO consommation (batiment_id, type_energie, quantite, cout, date_heure) VALUES (?, ?, ?, ?, ?)";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, c.getBatimentId());
            ps.setString(2, c.getTypeEnergie());
            ps.setDouble(3, c.getQuantite());
            ps.setDouble(4, c.getCout());
            ps.setString(5, c.getDateHeure().toString());
            ps.executeUpdate();
            System.out.println("Consommation ajoutée !");
        } catch (Exception e) {
            System.out.println("Erreur ajout consommation : " + e.getMessage());
        }
    }

    public void supprimer(int id) {
        String sql = "DELETE FROM consommation WHERE id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Consommation supprimée id=" + id);
        } catch (Exception e) {
            System.out.println("Erreur suppression : " + e.getMessage());
        }
    }

    public List<Consommation> getParBatiment(int batimentId) {
        List<Consommation> liste = new ArrayList<>();
        String sql = "SELECT * FROM consommation WHERE batiment_id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, batimentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Consommation c = new Consommation(
                        rs.getInt("id"),
                        rs.getInt("batiment_id"),
                        rs.getString("type_energie"),
                        rs.getDouble("quantite"),
                        rs.getDouble("cout"),
                        LocalDateTime.parse(rs.getString("date_heure"))
                );
                liste.add(c);
            }
        } catch (Exception e) {
            System.out.println("Erreur récupération : " + e.getMessage());
        }
        return liste;
    }

    public List<Consommation> getTous() {
        List<Consommation> liste = new ArrayList<>();
        String sql = "SELECT * FROM consommation";
        try {
            Statement stmt = DatabaseManager.getConnection().createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Consommation c = new Consommation(
                        rs.getInt("id"),
                        rs.getInt("batiment_id"),
                        rs.getString("type_energie"),
                        rs.getDouble("quantite"),
                        rs.getDouble("cout"),
                        LocalDateTime.parse(rs.getString("date_heure"))
                );
                liste.add(c);
            }
        } catch (Exception e) {
            System.out.println("Erreur récupération : " + e.getMessage());
        }
        return liste;
    }

    public double getCoutTotalParBatiment(int batimentId) {
        String sql = "SELECT SUM(cout) FROM consommation WHERE batiment_id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, batimentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (Exception e) {
            System.out.println("Erreur calcul coût : " + e.getMessage());
        }
        return 0;
    }

    public double getQuantiteTotaleParBatiment(int batimentId) {
        String sql = "SELECT SUM(quantite) FROM consommation WHERE batiment_id=?";
        try {
            PreparedStatement ps = DatabaseManager.getConnection().prepareStatement(sql);
            ps.setInt(1, batimentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (Exception e) {
            System.out.println("Erreur calcul quantité : " + e.getMessage());
        }
        return 0;
    }
}