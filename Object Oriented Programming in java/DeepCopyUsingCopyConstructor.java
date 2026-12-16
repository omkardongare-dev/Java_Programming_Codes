// Example of Deep Copy using Copy Constructor

import java.util.*;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    // Deep copy constructor
    Student(Student s) {
        this.name = s.name;
    }
}

public class DeepCopyUsingCopyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student("Omkar");
        Student s2 = new Student(s1); // Deep copy

        s2.name = "Sakshi"; // change name of s2
        System.out.println(s1.name); // Omkar
        System.out.println(s2.name); // Jaydeep
    }
}

