// Parameteerized Constructor

import java.util.*;

class Student {
    String name;
    int age;

    Student(String n, int a) {  // parameterized
        name = n;
        age = a;
    }

    void show() {
        System.out.println(name + " - " + age);
    }
}

public class ParameteerizedConstructor {
    public static void main(String[] args) {
        Student s1 = new Student("Jay", 21);
        s1.show();
    }
}