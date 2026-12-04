package com.example.seminar4;


import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.util.Arrays;
import java.util.List;

public class Drona implements Parcelable {

    private String model;
    private int autonomieMinute;
    private String categorie;
    private String rezolutieCamera;
    private boolean areGPS;
    private float rating;
    private String[] accesorii;

    public Drona() {
    }

    public Drona(String model, int autonomieMinute, String categorie, String rezolutieCamera,
                 boolean areGPS, float rating, List<String> accesorii) {
        this.model = model;
        this.autonomieMinute = autonomieMinute;
        this.categorie = categorie;
        this.rezolutieCamera = rezolutieCamera;
        this.areGPS = areGPS;
        this.rating = rating;
        this.accesorii = accesorii.toArray(new String[0]);
    }

    protected Drona(Parcel in) {
        model = in.readString();
        autonomieMinute = in.readInt();
        categorie = in.readString();
        rezolutieCamera = in.readString();
        areGPS = in.readByte() != 0;
        rating = in.readFloat();
        accesorii = in.createStringArray();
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
        dest.writeString(categorie);
        dest.writeString(rezolutieCamera);
        dest.writeByte((byte) (areGPS ? 1 : 0));
        dest.writeFloat(rating);
        dest.writeStringArray(accesorii);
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

    public String getCategorie() {
        return categorie;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getRezolutieCamera() {
        return rezolutieCamera;
    }

    public void setRezolutieCamera(String rezolutieCamera) {
        this.rezolutieCamera = rezolutieCamera;
    }

    public boolean isAreGPS() {
        return areGPS;
    }

    public void setAreGPS(boolean areGPS) {
        this.areGPS = areGPS;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String[] getAccesorii() {
        return accesorii;
    }

    public void setAccesorii(String[] accesorii) {
        this.accesorii = accesorii;
    }

    @NonNull
    @Override
    public String toString() {
        return "Drona{" +
                "model='" + model + '\'' +
                ", autonomieMinute=" + autonomieMinute +
                ", categorie='" + categorie + '\'' +
                ", rezolutieCamera='" + rezolutieCamera + '\'' +
                ", areGPS=" + areGPS +
                ", rating=" + rating +
                ", accesorii=" + Arrays.toString(accesorii) +
                '}';
    }
}
