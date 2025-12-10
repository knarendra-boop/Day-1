package org.example;

public class car {
    String brand;
    int year;
    public car(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    void displayInfo() {
        System.out.println("car brand "+ brand + "car year " + year);
    }
}
class classObject{
    public static void main(String[] args) {
        car car = new car("toyata",2013);
        car.displayInfo();
    }
}
