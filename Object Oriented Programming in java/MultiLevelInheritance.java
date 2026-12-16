// multi-level inheritance 

import java.util.*;

// Base class (Grandparent)
class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

// Derived class (Parent)
class Dog extends Animal {
    void bark() {
        System.out.println("Barking...");
    }
}

// Further derived class (Child)
class Puppy extends Dog {
    void weep() {
        System.out.println("Weeping...");
    }
}

public class MultiLevelInheritance {
    public static void main(String[] args) {
        Puppy p = new Puppy();  // object of lowest class
        p.eat();   // from Animal
        p.bark();  // from Dog
        p.weep();  // from Puppy
    }
}
