// Encapsulation in java

import java.util.*;

class Student {
    // private data member
    private int age;

    // setter method
    public void setAge(int a) {
        if (a > 0) { // simple validation
            age = a;
        } else {
            System.out.println("Invalid age!");
        }
    }

    // getter method
    public int getAge() {
        return age;
    }
}

public class Encapsulation {
    public static void main(String[] args) {
        Student s = new Student();
        s.setAge(20); // setting age
        System.out.println(s.getAge()); // getting age
    }
}