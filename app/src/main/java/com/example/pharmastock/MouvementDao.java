/*
 * Projet : PharmaStock
 * Fichier : MouvementDao.java
 * Description : Opérations d'accès à l'historique des mouvements de stock
 * Responsable(s) :
 * - À compléter avec le groupe
 */
package com.example.pharmastock;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MouvementDao {

    @Insert
    long insert(MouvementStock mouvement);

    @Query("SELECT * FROM mouvement_stock ORDER BY id DESC")
    List<MouvementStock> getAll();

    @Query("SELECT * FROM mouvement_stock WHERE medicamentId = :medicamentId ORDER BY id DESC")
    List<MouvementStock> getByMedicament(int medicamentId);
}
