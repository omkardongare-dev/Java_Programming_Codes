// print 1 to 5 numbers

import java.util.*;

public class PrintNumbers {
    static void printNum(int n) {
        if (n == 0)
            return; // base case
        printNum(n - 1); // recursive call
        System.out.println(n);
    }

    public static void main(String[] args) {
        printNum(5);
    }
}
