/*
 * Projet : PharmaStock
 * Fichier : DataStore.java
 * Description : Accès aux données pour les activités (délègue à la base Room)
 * Responsable(s) :
 * - Faria Oumayma
 */
package com.example.pharmastock;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

public class DataStore {

    public static final String[] CATEGORIES = {
            "Antalgique", "Antibiotique", "Anti-inflammatoire",
            "Antispasmodique", "Vitamine", "Digestif", "Antiallergique"
    };

    public static List<Medicament> getAll(Context context) {
        return AppDatabase.get(context).medicamentDao().getAll();
    }

    public static Medicament getById(Context context, int id) {
        return AppDatabase.get(context).medicamentDao().getById(id);
    }

    /** Ajoute un médicament (id = 0) ou met à jour un existant. */
    public static void save(Context context, Medicament medicament) {
        if (medicament.getId() == 0) {
            long newId = AppDatabase.get(context).medicamentDao().insert(medicament);
            medicament.setId((int) newId);
        } else {
            AppDatabase.get(context).medicamentDao().update(medicament);
        }
    }

    public static void delete(Context context, Medicament medicament) {
        AppDatabase.get(context).medicamentDao().delete(medicament);
    }

    public static void enregistrerMouvement(Context context, MouvementStock mouvement) {
        AppDatabase.get(context).mouvementDao().insert(mouvement);
    }

    /** Médicaments de démonstration, insérés à la première ouverture de la base. */
    static List<Medicament> donneesDeDepart() {
        List<Medicament> liste = new ArrayList<>();
        liste.add(new Medicament("Doliprane 1000mg", "Antalgique", 120, 15.50, 20, "20/10/2028", "Sothema", false));
        liste.add(new Medicament("Amoxicilline 500mg", "Antibiotique", 8, 32.00, 15, "15/01/2027", "Cooper Pharma", true));
        liste.add(new Medicament("Ibuprofène 400mg", "Anti-inflammatoire", 60, 22.00, 20, "30/06/2028", "Laprophan", false));
        liste.add(new Medicament("Augmentin 1g", "Antibiotique", 45, 68.50, 15, "10/12/2026", "Cooper Pharma", true));
        liste.add(new Medicament("Spasfon", "Antispasmodique", 80, 28.00, 25, "05/09/2028", "Sothema", false));
        liste.add(new Medicament("Vitamine C 500mg", "Vitamine", 12, 18.00, 20, "01/03/2028", "Laprophan", false));
        liste.add(new Medicament("Smecta", "Digestif", 90, 24.50, 30, "18/11/2028", "Sothema", false));
        liste.add(new Medicament("Aerius 5mg", "Antiallergique", 35, 49.00, 10, "22/07/2028", "Cooper Pharma", false));
        return liste;
    }
}
