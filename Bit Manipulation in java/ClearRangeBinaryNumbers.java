// clear range of bits

import java.util.*;

public class ClearRangeBinaryNumbers {
    public static int clearIbits(int n, int i, int j) {
        int a = ((~0) << (j+1));
        int b = (1<<i)-1;
        int BitMask = a | b;
        return n & BitMask;
    }

    public static void main(String[] args) {
        System.out.println(clearIbits(5, 9, 4));
    }
}