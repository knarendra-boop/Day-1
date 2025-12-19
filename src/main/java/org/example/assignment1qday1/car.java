package org.example.assignment1qday1;

public class car {
    String brand;
    int year;

    public car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void displayInfo() {
        System.out.println("car brand " + brand + "car year " + year);
    }
}
