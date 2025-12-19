package org.example.assignment3Qday1;

public class preminumuserapp {
    public static void main(String[] args) {
        User normalUser = new User();
        User premiumUser = new PremiumUser(); // polymorphism
        System.out.println("Normal user fee: " +
                normalUser.calculateFee(1000));
        System.out.println("Premium user fee: " +
                premiumUser.calculateFee(1000));
    }
}
