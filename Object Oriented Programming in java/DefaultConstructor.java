// Default Constructor (Non-Parameterized constructor)

import java.util.*;

class Student {
    Student() {
        System.out.println("Default constructor called!");
    }
}

public class DefaultConstructor {
    public static void main(String[] args) {
        Student s1 = new Student(); // automatically calls constructor
    }
}