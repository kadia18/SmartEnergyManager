package com.smartenergy.model;

import java.time.LocalDateTime;

public class Consommation {

    private int id;
    private int batimentId;
    private String typeEnergie; // "Electricité", "Eau","Gaz"
    private double quantite; // La quantité consommée en kWh
    private double cout; // Le prix en euros
    private LocalDateTime dateHeure;

    public Consommation(int id, int batimentId, String typeEnergie, double quantite, double cout, LocalDateTime dateHeure) {
        this.id = id;
        this.batimentId = batimentId;
        this.typeEnergie = typeEnergie;
        this.quantite = quantite;
        this.cout = cout;
        this.dateHeure = dateHeure;
    }

    public int getId() { return id; }
    public int getBatimentId() { return batimentId; }
    public String getTypeEnergie() { return typeEnergie; }
    public double getQuantite() { return quantite; }
    public double getCout() { return cout; }
    public LocalDateTime getDateHeure() { return dateHeure; }

    public void setId(int id) { this.id = id; }
    public void setBatimentId(int batimentId) { this.batimentId = batimentId; }
    public void setTypeEnergie(String typeEnergie) { this.typeEnergie = typeEnergie; }
    public void setQuantite(double quantite) { this.quantite = quantite; }
    public void setCout(double cout) { this.cout = cout; }
    public void setDateHeure(LocalDateTime dateHeure) { this.dateHeure = dateHeure; }

    @Override
    public String toString() {
        return typeEnergie + " - " + quantite + " unités - " + cout + "€";
    }
}