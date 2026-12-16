// Abstraction in java
// 1--> Abstract class in java

import java.util.*;

// Abstract class
abstract class Animal {
    // Abstract method (no implementation)
    abstract void sound();

    // Non-abstract method
    void sleep() {
        System.out.println("Animals need rest.");
    }
}

// Subclass (inherits Animal)
class Dog extends Animal {
    // Implementing the abstract method
    void sound() {
        System.out.println("Dog barks: Woof! Woof!");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        // Animal a = new Animal();      Not allowed (abstract)
        Dog d = new Dog();
        d.sound(); // calls implemented method
        d.sleep(); // calls parent class method
    }
}