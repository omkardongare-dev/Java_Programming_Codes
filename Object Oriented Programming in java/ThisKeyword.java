// this keyword in java

import java.util.*;

public class ThisKeyword {
    public static void main(String[] args) {
        Student s1 = new Student("Omkar", 20);
        s1.display();
    }
}

class Student {
    String name;
    int age;

    Student(String name, int age) {
        this.name = name; // 'this' refers to the current object
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}


