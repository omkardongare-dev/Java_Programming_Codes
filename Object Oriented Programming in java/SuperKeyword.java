// Super keyword in java

import java.util.*;

class Animal {
    String color = "white";
}

class Dog extends Animal {
    String color = "black";

    void display() {
        System.out.println("Dog color: " + color);
        System.out.println("Animal color: " + super.color);
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.display();
    }
}