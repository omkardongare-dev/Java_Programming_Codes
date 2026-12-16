// print X to the power n

import java.util.*;

public class PrintXtoThePowerN {
    public static int power(int x, int n) {
        // Base case
        if (n == 0) {
            return 1;
        }

        // Recursive call
        return x * power(x, n - 1);
    }

    public static void main(String[] args) {
        int x = 2, n = 5;
        System.out.println(x + " to the power " + n + " = " + power(x, n));
    }
}

/*
// print x^n in O(logn)

import java.util.*;

public class Recursion {
    public static int power(int x, int n) {
        // Base case
        if (n == 0)
            return 1;

        // Recursive call to calculate x^(n/2)
        int halfPower = power(x, n / 2);

        // If n is even
        if (n % 2 == 0)
            return halfPower * halfPower;
        else // If n is odd
            return x * halfPower * halfPower;
    }

    public static void main(String[] args) {
        int x = 2, n = 10;
        System.out.println(x + "^" + n + " = " + power(x, n));
    }
}

*/