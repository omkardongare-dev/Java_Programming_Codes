// print sum of first n natural numbers

import java.util.*;

public class SumofNumbers {
    public static int PrintSum(int n) {
        if (n == 1) {
            return 1;
        }
        int Snm1 = PrintSum(n - 1);
        int Sn = n + Snm1;
        return Sn;
    }

    public static void main(String[] args) {
        int n = 10;
        System.out.println(PrintSum(n));
    }
}