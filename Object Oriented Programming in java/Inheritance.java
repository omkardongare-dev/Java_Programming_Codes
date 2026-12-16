// Inheritance in java

import java.util.*;

public class Inheritance {

    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
    }
}

// Base class
class animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("bresthes");
    }
}

// Derived class
class Fish extends animal {
    int fins;

    void swim() {
        System.out.println("swim in water");
    }
}
