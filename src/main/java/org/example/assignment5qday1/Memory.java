package org.example.assignment5qday1;

public class Memory {



        public static void main(String[] args) {

            int a = 5;
            // a   stored in STACK

            double b = 10.5;
            // b prmitives stored in STACK

            String s1 = "Hello";
            //        s1 is a reference variable  stored in STACK
            //           "Hello" String object → stored in HEAP (String Pool)

            String s2 = new String("World");
            // s2 is a reference variable  stored in STACK
            // new String("World") object  stored in HEAP

           // Student st1 = new Student();
            // st1 is a reference variable  stored in STACK
        }                               // new Student() object  stored in HEAP

        }

