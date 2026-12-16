// Check if a given number is odd or even

import java.util.*;

public class OddorEvenNumber {
    public static void OddorEven(int n) {
        int bitMask = 1;

        if ((n & bitMask) == 0) {
            // even number
            System.out.println("even number");
        } else {
            System.out.println("odd numbers");
        }
    }

    public static void main(String[] args) {
        OddorEven(3);
        OddorEven(6);
        OddorEven(5);
    }
}
