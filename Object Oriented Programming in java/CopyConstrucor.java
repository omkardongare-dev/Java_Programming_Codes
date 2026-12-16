// Copy Construcor

import java.util.*;

class Student {
    String name;
    int age;

    // Parameterized constructor
    Student(String n, int a) {
        name = n;
        age = a;
    }

    // Copy constructor
    Student(Student s) {
        name = s.name;
        age = s.age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class CopyConstrucor {
    public static void main(String[] args) {
        Student s1 = new Student("Omkar", 20);  // original object
        Student s2 = new Student(s1);           // copy object using copy constructor

        s1.display();
        s2.display();
    }
}