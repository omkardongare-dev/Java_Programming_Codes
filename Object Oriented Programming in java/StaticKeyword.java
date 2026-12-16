// Static Keyword in java

import java.util.*;

class Student {
    int rollno;
    String name;
    static String college = "KJ College";  // shared by all students

    Student(int r, String n) {
        rollno = r;
        name = n;
    }

    void display() {
        System.out.println(rollno + " " + name + " " + college);
    }
}

public class StaticKeyword {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Omkar");
        Student s2 = new Student(2, "Sakshi");

        s1.display();
        s2.display();
    }
}
