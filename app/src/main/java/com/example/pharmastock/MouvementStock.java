/*
 * Projet : PharmaStock
 * Fichier : MouvementStock.java
 * Description : Entité Room représentant une entrée ou une sortie de stock (table "mouvement_stock")
 * Responsable(s) :
 * - À compléter avec le groupe
 */
package com.example.pharmastock;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "mouvement_stock")
public class MouvementStock {

    public static final String ENTREE = "ENTREE";
    public static final String SORTIE = "SORTIE";

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int medicamentId;
    private String type;      // ENTREE ou SORTIE
    private int quantite;
    private String date;      // dd/MM/yyyy
    private String heure;     // HH:mm

    public MouvementStock() { }

    @Ignore
    public MouvementStock(int medicamentId, String type, int quantite, String date, String heure) {
        this.medicamentId = medicamentId;
        this.type = type;
        this.quantite = quantite;
        this.date = date;
        this.heure = heure;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMedicamentId() { return medicamentId; }
    public void setMedicamentId(int medicamentId) { this.medicamentId = medicamentId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getHeure() { return heure; }
    public void setHeure(String heure) { this.heure = heure; }
}
