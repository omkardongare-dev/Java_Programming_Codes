// Classes And Objects in java

import java.util.*;

public class ClassesAndObjects {

    public static void main(String[] args) {
        pen p1 = new pen(); // created a pen object called p
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        // p1.setColor("Yellow");
        p1.color = "yellow";
        System.out.println(p1.color);
    }

}

class pen {
    // properties + functions

    String color;
    int tip;

    void setColor(String newColor) {
        color = newColor;
    }

    void setTip(int newTip) {
        tip = newTip;
    }
}

class student {
    String name;
    int age;
    float percentage; // cgpa

    void calculatePercentage(int phy, int chem, int math) {
        percentage = (phy + chem + math) / 3;

    }
}
