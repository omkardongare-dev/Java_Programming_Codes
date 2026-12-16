// Constructors in java

import java.util.*;

public class Constructors {

    public static void main(String[] args) {
        Student s1 = new Student("Omkar");
        System.out.println(s1.name);
    }
}

class Student {
    String name;
    int age;

    Student(String name) {
        this.name = name;
    }
}