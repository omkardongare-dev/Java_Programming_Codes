// Polymorphism in java
// 1- Method overloading in polymorphism

import java.util.*;

class MathOperation {
    // same method name, different parameters
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        MathOperation obj = new MathOperation();
        System.out.println(obj.add(5, 10));     // calls first add()
        System.out.println(obj.add(5, 10, 15)); // calls second add()
    }
}
