package org.example;
//Encapsulation
public class Persons {
    private int age;
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name=name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if(age>0 && age<=120) {
            this.age = age;
            System.out.println("person is eligible to vote");
        }else {
            System.out.println("person is not eligible to vote");
        }

    }
}
class PersonApp {
    public static void main(String[] args) {
//        Persons p = new Persons();
//        p.setName("rohan");
//        p.setAge(12);
//        System.out.println("name" + p.getName());
//        System.out.println("age" + p.getAge());

        String s  = "123";
        int x = Integer.parseInt(s);
        System.out.print(s);
        System.out.print(x);

        System.out.println("----------");
        int s1 = 1234;
        String x2 = String.valueOf(s1);
        System.out.print(x2);
    }
}