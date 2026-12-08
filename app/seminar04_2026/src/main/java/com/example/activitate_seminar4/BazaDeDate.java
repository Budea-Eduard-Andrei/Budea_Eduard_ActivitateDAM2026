package com.example.activitate_seminar4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Baterie.class}, version = 1, exportSchema = false)
public abstract class BazaDeDate extends RoomDatabase {

    private static BazaDeDate instanta;

    public abstract BaterieDao baterieDao();

    public static BazaDeDate getInstance(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(context.getApplicationContext(),
                            BazaDeDate.class, "baterii.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}