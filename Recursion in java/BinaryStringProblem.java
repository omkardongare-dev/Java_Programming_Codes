// Binary String Problem

import java.util.*;

public class BinaryStringProblem {

    public static void printBinString(int n, int lastplace, String str) {

        // kaam
        // if (lastplace == 0) {
        // sit 0 on chair n
        // printBinString(n - 1, 0, str.append("0"));
        // printBinString(n - 1, 1, str.append("1"));
        // } else
        // printBinString(n - 1, 0, str.append("0"));

        // base case
        if (n == 0) {
            System.out.println(str);
            return;
        }

        // kaam
        printBinString(n - 1, 0, str + "0");

        if (lastplace == 0) {
            printBinString(n - 1, 1, str + "1");
        }
    }

    public static void main(String[] args) {
        printBinString(5, 0, "");
    }
}