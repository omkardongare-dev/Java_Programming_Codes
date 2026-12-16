// clear last i bit

import java.util.*;

public class ClearLastBitInBinaryNumbers {
    public static int clearithbits(int n, int i) {
        int BitMask = (~0) << i;
        return n & BitMask;
    }

    public static void main(String[] args) {
        System.out.println(clearithbits(5, 9));
    }
}