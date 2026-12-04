package com.example.myapplication;


import androidx.annotation.NonNull;

public class Produs {
    private String titlu;
    private int an;
    private boolean disponibil;

    public Produs() {
    }

    public Produs(String titlu, int an, boolean disponibil) {
        this.titlu = titlu;
        this.an = an;
        this.disponibil = disponibil;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public int getAn() {
        return an;
    }

    public void setAn(int an) {
        this.an = an;
    }

    public boolean isDisponibil() {
        return disponibil;
    }

    public void setDisponibil(boolean disponibil) {
        this.disponibil = disponibil;
    }

    @NonNull
    @Override
    public String toString() {
        return titlu + " (" + an + ") - " + (disponibil ? "Disponibil" : "Indisponibil");
    }
}