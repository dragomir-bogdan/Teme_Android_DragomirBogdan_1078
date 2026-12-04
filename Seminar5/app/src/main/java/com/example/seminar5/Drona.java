package com.example.seminar5;


import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

public class Drona implements Parcelable {

    private String model;
    private int autonomieMinute;
    private boolean areGPS;
    private String categorie;
    private String dataExpirare;

    public Drona() {
    }

    public Drona(String model, int autonomieMinute, boolean areGPS, String categorie, String dataExpirare) {
        this.model = model;
        this.autonomieMinute = autonomieMinute;
        this.areGPS = areGPS;
        this.categorie = categorie;
        this.dataExpirare = dataExpirare;
    }

    protected Drona(Parcel in) {
        model = in.readString();
        autonomieMinute = in.readInt();
        areGPS = in.readByte() != 0;
        categorie = in.readString();
        dataExpirare = in.readString();
    }

    public static final Creator<Drona> CREATOR = new Creator<Drona>() {
        @Override
        public Drona createFromParcel(Parcel in) {
            return new Drona(in);
        }

        @Override
        public Drona[] newArray(int size) {
            return new Drona[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(model);
        dest.writeInt(autonomieMinute);
        dest.writeByte((byte) (areGPS ? 1 : 0));
        dest.writeString(categorie);
        dest.writeString(dataExpirare);
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getAutonomieMinute() {
        return autonomieMinute;
    }

    public void setAutonomieMinute(int autonomieMinute) {
        this.autonomieMinute = autonomieMinute;
    }

    public boolean isAreGPS() {
        return areGPS;
    }

    public void setAreGPS(boolean areGPS) {
        this.areGPS = areGPS;
    }

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getDataExpirare() {
        return dataExpirare;
    }

    public void setDataExpirare(String dataExpirare) {
        this.dataExpirare = dataExpirare;
    }

    @NonNull
    @Override
    public String toString() {
        return "Drona{" +
                "Model='" + model + '\'' +
                ", Autonomie=" + autonomieMinute +
                ", AreGPS=" + areGPS +
                ", Categorie='" + categorie + '\'' +
                ", DataExpirare=" + dataExpirare +
                '}';
    }
}