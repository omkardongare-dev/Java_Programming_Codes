// Method overriding in polymorphism

import java.util.*;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound() {  // overridden method
        System.out.println("Dog barks");
    }
}

public class MethodOverridingInPolymorphism {
    public static void main(String[] args) {
        Animal a = new Dog(); // reference of parent, object of child
        a.sound(); // calls Dog's method (runtime decision)
    }
}