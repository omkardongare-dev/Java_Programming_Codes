// 2--> Abstract using Interfaces

import java.util.*;

// Interface
interface Vehicle {
    void start(); // abstract method

    void stop(); // abstract method
}

// Class implementing interface
class Car implements Vehicle {
    public void start() {
        System.out.println("Car starts with a key.");
    }

    public void stop() {
        System.out.println("Car stops when brake is applied.");
    }
}

// Another class implementing interface
class Bike implements Vehicle {
    public void start() {
        System.out.println("Bike starts with a self-start button.");
    }

    public void stop() {
        System.out.println("Bike stops with hand brakes.");
    }
}

public class AbstractUsingInterfaces {
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        v1.start();
        v1.stop();

        Vehicle v2 = new Bike();
        v2.start();
        v2.stop();
    }
}
