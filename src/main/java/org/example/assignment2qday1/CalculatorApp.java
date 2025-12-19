package org.example.assignment2qday1;

public class CalculatorApp {
    public static void main(String[] args) {
        System.out.println(Calculator.add(10, 20));         // int version
        System.out.println(Calculator.add(10.5, 20.5));     // double version
        System.out.println(Calculator.add(1, 2, 3));        // 3 int version
        System.out.println(Calculator.add(5, 2.5));         // int + double
    }
}
