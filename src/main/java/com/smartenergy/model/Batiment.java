package com.smartenergy.model;

public class Batiment {
    private int id;
    private String nom;
    private String type;
    private String adresse;
    private double superficie;

    public Batiment(int id, String nom, String type, String adresse, double superficie) {
        this.id = id;
        this.nom = nom;
        this.type = type;
        this.adresse = adresse;
        this.superficie = superficie;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getType() { return type; }
    public String getAdresse() { return adresse; }
    public double getSuperficie() { return superficie; }

    public void setId(int id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setType(String type) { this.type = type; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public void setSuperficie(double superficie) { this.superficie = superficie; }

    @Override
    public String toString() {
        return nom + " (" + type + ")";
    }
}
