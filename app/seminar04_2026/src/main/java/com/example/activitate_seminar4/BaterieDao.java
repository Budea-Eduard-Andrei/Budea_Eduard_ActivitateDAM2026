package com.example.activitate_seminar4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface BaterieDao {

    @Insert
    long insert(Baterie baterie);

    @Query("SELECT * FROM baterii")
    List<Baterie> getAll();

    @Query("SELECT * FROM baterii WHERE marca = :marca LIMIT 1")
    Baterie getDupaMarca(String marca);

    @Update
    void update(Baterie baterie);

    @Delete
    void delete(Baterie baterie);

    @Query("SELECT COUNT(*) FROM baterii")
    int getNumarBaterii();

    @Query("SELECT * FROM baterii WHERE capacitate >= :minim")
    List<Baterie> getCuCapacitateMinima(int minim);

    @Query("SELECT * FROM baterii WHERE esteReincarcabila = :areFastCharge")
    List<Baterie> getDupaFastCharge(boolean areFastCharge);

    @Query("SELECT * FROM baterii ORDER BY capacitate DESC")
    List<Baterie> getOrdonateDupaCapacitate();
}