package com.example.seminar12;

public class Phone {
    private int id;
    private String model;
    private int year;
    private double price;

    public Phone(int id, String model, int year, double price) {
        this.id = id;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    public int getId() { return id; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return id + " | " + model + " | An: " + year + " | Preț: " + price;
    }
}