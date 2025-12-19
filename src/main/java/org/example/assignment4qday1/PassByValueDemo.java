package org.example.assignment4qday1;

public class PassByValueDemo {

    public static void main(String[] args) {   //  Primitive  - copy the number
                                                //Object  - copy the house address

        int a = 10;
        System.out.println("a before = " + a);
        changePrimitive(a);
        System.out.println("a after  = " + a);

        int[] arr = {10};
        System.out.println("\narr before = " + arr[0]);
        changeReference(arr);
        System.out.println("arr after  = " + arr[0]);
    }

    static void changePrimitive(int x) {
        x = 20;
        System.out.println("inside method x = " + x);
    }

    static void changeReference(int[] a) {
        a[0] = 20;
        System.out.println("inside method a[0] = " + a[0]);
    }
}
