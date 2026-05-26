package com.smartenergy.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:smartenergy.db";
    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(URL);
                System.out.println("Connexion SQLite OK");
                creerTables();
            } catch (Exception e) {
                System.out.println("Erreur connexion : " + e.getMessage());
            }
        }
        return connection;
    }

    private static void creerTables() {
        String sqlBatiment = "CREATE TABLE IF NOT EXISTS batiment (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nom TEXT NOT NULL," +
                "type TEXT NOT NULL," +
                "adresse TEXT," +
                "superficie REAL)";

        String sqlConsommation = "CREATE TABLE IF NOT EXISTS consommation (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "batiment_id INTEGER NOT NULL," +
                "type_energie TEXT NOT NULL," +
                "quantite REAL NOT NULL," +
                "cout REAL NOT NULL," +
                "date_heure TEXT NOT NULL," +
                "FOREIGN KEY (batiment_id) REFERENCES batiment(id))";

        try {
            Statement stmt = connection.createStatement();
            stmt.execute(sqlBatiment);
            stmt.execute(sqlConsommation);
            System.out.println("Tables créées OK");
        } catch (Exception e) {
            System.out.println("Erreur création tables : " + e.getMessage());
        }
    }
}