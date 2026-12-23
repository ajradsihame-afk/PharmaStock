/*
 * Projet : PharmaStock
 * Fichier : Medicament.java
 * Description : Entité Room représentant un médicament (table "medicament")
 * Responsable(s) :
 * - Ajrad Sihame
 */
package com.example.pharmastock;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

@Entity(tableName = "medicament")
public class Medicament {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nom;
    private String categorie;
    private int quantite;
    private double prix;
    private int seuilAlerte;
    private String dateExpiration; // format dd/MM/yyyy
    private String fournisseur;
    private boolean ordonnance;

    /** Constructeur vide utilisé par Room pour relire la base. */
    public Medicament() { }

    @Ignore
    public Medicament(String nom, String categorie, int quantite, double prix,
                      int seuilAlerte, String dateExpiration, String fournisseur,
                      boolean ordonnance) {
        this.nom = nom;
        this.categorie = categorie;
        this.quantite = quantite;
        this.prix = prix;
        this.seuilAlerte = seuilAlerte;
        this.dateExpiration = dateExpiration;
        this.fournisseur = fournisseur;
        this.ordonnance = ordonnance;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public int getSeuilAlerte() { return seuilAlerte; }
    public void setSeuilAlerte(int seuilAlerte) { this.seuilAlerte = seuilAlerte; }
    public String getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(String dateExpiration) { this.dateExpiration = dateExpiration; }
    public String getFournisseur() { return fournisseur; }
    public void setFournisseur(String fournisseur) { this.fournisseur = fournisseur; }
    public boolean isOrdonnance() { return ordonnance; }
    public void setOrdonnance(boolean ordonnance) { this.ordonnance = ordonnance; }

    /** Stock faible : quantité inférieure ou égale au seuil d'alerte. */
    public boolean isStockFaible() {
        return quantite <= seuilAlerte;
    }

    /** Péremption proche : expire dans 90 jours ou moins (ou déjà expiré). */
    public boolean isProcheExpiration() {
        try {
            Date exp = new SimpleDateFormat("dd/MM/yyyy", Locale.FRANCE).parse(dateExpiration);
            long jours = (exp.getTime() - System.currentTimeMillis()) / (1000L * 60 * 60 * 24);
            return jours <= 90;
        } catch (Exception e) {
            return false;
        }
    }
}
