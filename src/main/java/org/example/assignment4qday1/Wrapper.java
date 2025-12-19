package org.example.assignment4qday1;

public class Wrapper {

    public static void main(String[] args) {
        // primitive type
        int a = 10;
        // Integer object (wrapper)   INTERNALLY JAVA DOES Integer b = Integer.valueOf(a);
        Integer num = a;   // Java converts automatically
        System.out.println("a = " + a);
        System.out.println("num = " + num);
        // another wrapper example
        Integer price = 50;
        // convert wrapper to primitive
        int total = price;
        System.out.println("price = " + price);
        System.out.println("total = " + total);

        // changing wrapper value
        Integer x = 30;
        x = 40;   // new value

        System.out.println("x = " + x);

        // comparison
        Integer m = 100;
        Integer n = 100;


        System.out.println("m == n : " + (m == n));
        System.out.println("m.equals(n) : " + m.equals(n));


    }
}
