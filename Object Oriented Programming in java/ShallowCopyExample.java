// Shallow Copy example

import java.util.*;

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

public class ShallowCopyExample {
    public static void main(String[] args) {
        Student s1 = new Student("Omkar");
        Student s2 = s1; // Shallow copy (both refer to same object)

        s2.name = "Sakshi"; // change name via s2
        System.out.println(s1.name); // Omkar or Jaydeep?
    }
}