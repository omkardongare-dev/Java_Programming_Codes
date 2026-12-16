// clear ith bit in binary numbers

import java.util.*;

public class ClearBitInBinaryNumbers {
    public static int clearithBit(int n, int i) {
        int bitMask = ~(1 << i);
        return n & bitMask;
    }

    public static void main(String[] args) {
        System.out.println(clearithBit(5, 8));
    }
}