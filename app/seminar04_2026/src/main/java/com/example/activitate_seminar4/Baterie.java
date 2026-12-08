package com.example.activitate_seminar4;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

@Entity(tableName = "baterii")
public class Baterie implements Parcelable {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String marca;
    private int capacitate;
    private boolean esteReincarcabila;
    private String putereIncarcare;

    public Baterie(String marca, int capacitate, boolean esteReincarcabila) {
        this.marca = marca;
        this.capacitate = capacitate;
        this.esteReincarcabila = esteReincarcabila;
    }

    @Ignore
    protected Baterie(Parcel in) {
        id = in.readInt();
        marca = in.readString();
        capacitate = in.readInt();
        esteReincarcabila = in.readByte() != 0;
        putereIncarcare = in.readString();
    }

    public static final Creator<Baterie> CREATOR = new Creator<Baterie>() {
        @Override
        public Baterie createFromParcel(Parcel in) {
            return new Baterie(in);
        }

        @Override
        public Baterie[] newArray(int size) {
            return new Baterie[size];
        }
    };

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMarca() { return marca; }
    public int getCapacitate() { return capacitate; }
    public boolean isEsteReincarcabila() { return esteReincarcabila; }

    public String getPutereIncarcare() { return putereIncarcare; }
    public void setPutereIncarcare(String putereIncarcare) { this.putereIncarcare = putereIncarcare; }

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(marca);
        dest.writeInt(capacitate);
        dest.writeByte((byte) (esteReincarcabila ? 1 : 0));
        dest.writeString(putereIncarcare);
    }

    @Override
    public String toString() {
        return "Baterie " + marca + " - Capacitate: " + capacitate + "mAh (Fast charge: " + (esteReincarcabila ? "Da" : "Nu") + ")";
    }
}