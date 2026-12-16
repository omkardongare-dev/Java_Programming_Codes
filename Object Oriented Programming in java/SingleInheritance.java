// Single inheritance

import java.util.*;

// Parent class
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

// Child class
class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class SingleInheritance {
    public static void main(String[] args) {
        Dog d = new Dog();  // object of child class
        d.eat();   // method from parent class
        d.bark();  // method from child class
    }
}