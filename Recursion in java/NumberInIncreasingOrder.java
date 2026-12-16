// print number in increassing order

import java.util.*;

public class NumberInIncreasingOrder {
    public static void printInc(int n) {
        if (n == 1) {
            System.out.println(n + " ");
            return;
        }
        printInc(n - 1);
        System.out.print(n + " ");

    }

    public static void main(String[] args) {
        printInc(10);
    }
} 