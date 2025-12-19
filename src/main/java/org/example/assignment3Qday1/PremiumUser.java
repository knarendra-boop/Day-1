package org.example.assignment3Qday1;

public class PremiumUser extends User {
    @Override
    public double calculateFee(double amount) {
        return amount * 0.02; //overideen
    }
}

