/*
 * Projet : PharmaStock
 * Fichier : MedicamentDao.java
 * Description : Opérations d'accès à la table des médicaments
 * Responsable(s) :
 * - À compléter avec le groupe
 */
package com.example.pharmastock;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface MedicamentDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    long insert(Medicament medicament);

    @Update
    int update(Medicament medicament);

    @Delete
    int delete(Medicament medicament);

    @Query("SELECT * FROM medicament")
    List<Medicament> getAll();

    @Query("SELECT * FROM medicament WHERE id = :id LIMIT 1")
    Medicament getById(int id);

    @Query("SELECT COUNT(*) FROM medicament")
    int count();
}
