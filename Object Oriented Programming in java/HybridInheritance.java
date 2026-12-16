// Hybrid inheritance

import java.util.*;

// Parent class
class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

// Interface 1
interface Pet {
    void play();
}

// Interface 2
interface Guard {
    void protect();
}

// Child class inheriting from both class and interfaces
class Dog extends Animal implements Pet, Guard {
    public void play() {
        System.out.println("Dog loves to play!");
    }

    public void protect() {
        System.out.println("Dog guards the house!");
    }
}

public class HybridInheritance {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat(); // from Animal class
        d.play(); // from Pet interface
        d.protect(); // from Guard interface
    }
}
