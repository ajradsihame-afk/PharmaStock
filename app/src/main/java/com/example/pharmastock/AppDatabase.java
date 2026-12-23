/*
 * Projet : PharmaStock
 * Fichier : AppDatabase.java
 * Description : Base de données Room de l'application (point d'entrée unique)
 * Responsable(s) :
 * - À compléter avec le groupe
 */
package com.example.pharmastock;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(
        entities = {Medicament.class, Utilisateur.class, MouvementStock.class},
        version = 1,
        exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase instance;

    public abstract MedicamentDao medicamentDao();
    public abstract UtilisateurDao utilisateurDao();
    public abstract MouvementDao mouvementDao();

    /**
     * Retourne l'instance unique de la base, et la crée au premier appel.
     * allowMainThreadQueries() est utilisé pour rester simple dans ce projet pédagogique ;
     * une version de production ferait ces accès dans un thread séparé.
     */
    public static AppDatabase get(Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    AppDatabase db = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "pharmastock.db")
                            .allowMainThreadQueries()
                            .build();
                    initialiser(db);
                    instance = db;
                }
            }
        }
        return instance;
    }

    /** Données de départ : compte administrateur et médicaments de démonstration. */
    private static void initialiser(AppDatabase db) {
        if (db.utilisateurDao().count() == 0) {
            db.utilisateurDao().insert(new Utilisateur("admin", Utilisateur.hash("1234")));
        }
        if (db.medicamentDao().count() == 0) {
            for (Medicament m : DataStore.donneesDeDepart()) {
                db.medicamentDao().insert(m);
            }
        }
    }
}
