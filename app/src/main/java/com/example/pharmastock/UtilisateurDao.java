/*
 * Projet : PharmaStock
 * Fichier : UtilisateurDao.java
 * Description : Opérations d'accès à la table des comptes pharmaciens
 * Responsable(s) :
 * - À compléter avec le groupe
 */
package com.example.pharmastock;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

@Dao
public interface UtilisateurDao {

    @Insert
    long insert(Utilisateur utilisateur);

    @Query("SELECT * FROM utilisateur WHERE login = :login LIMIT 1")
    Utilisateur findByLogin(String login);

    @Query("SELECT COUNT(*) FROM utilisateur")
    int count();
}
