/*
 * Projet : PharmaStock
 * Fichier : DataStore.java
 * Description : Données fictives partagées entre les activités
 * Responsable(s) :
 * - Faria Oumayma
 */
package com.example.pharmastock;

import java.util.ArrayList;

public class DataStore {

    public static final String[] CATEGORIES = {
            "Antalgique", "Antibiotique", "Anti-inflammatoire",
            "Antispasmodique", "Vitamine", "Digestif", "Antiallergique"
    };

    public static ArrayList<Medicament> medicaments = new ArrayList<>();

    static {
        medicaments.add(new Medicament("Doliprane 1000mg", "Antalgique", 120, 15.50, 20, "20/10/2028", "Sothema", false));
        medicaments.add(new Medicament("Amoxicilline 500mg", "Antibiotique", 8, 32.00, 15, "15/01/2027", "Cooper Pharma", true));
        medicaments.add(new Medicament("Ibuprofène 400mg", "Anti-inflammatoire", 60, 22.00, 20, "30/06/2028", "Laprophan", false));
        medicaments.add(new Medicament("Augmentin 1g", "Antibiotique", 45, 68.50, 15, "10/12/2026", "Cooper Pharma", true));
        medicaments.add(new Medicament("Spasfon", "Antispasmodique", 80, 28.00, 25, "05/09/2028", "Sothema", false));
        medicaments.add(new Medicament("Vitamine C 500mg", "Vitamine", 12, 18.00, 20, "01/03/2028", "Laprophan", false));
        medicaments.add(new Medicament("Smecta", "Digestif", 90, 24.50, 30, "18/11/2028", "Sothema", false));
        medicaments.add(new Medicament("Aerius 5mg", "Antiallergique", 35, 49.00, 10, "22/07/2028", "Cooper Pharma", false));
    }

    public static Medicament getByNom(String nom) {
        for (Medicament m : medicaments) {
            if (m.getNom().equals(nom)) {
                return m;
            }
        }
        return null;
    }
}
