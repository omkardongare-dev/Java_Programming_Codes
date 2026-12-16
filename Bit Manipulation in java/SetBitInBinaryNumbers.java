// set ith bit in binary numbers

import java.util.*;

public class SetBitInBinaryNumbers {
    public static int setithBit(int n, int i) {
        int bitMask = 1 << i;
        return n | bitMask;
    }

    public static void main(String[] args) {
        System.out.println(setithBit(5, 8));
    }
}