// update ith bit operator

import java.util.*;

public class UpdateBitInBinaryNumbers {

    public static int updateIthBit(int n, int i, int newBit) {
        // clear ith bit
        n = n & ~(1 << i);

        // set ith bit according to newBit
        int bitMask = newBit << i;
        return n | bitMask;
    }

    public static void main(String[] args) {
        System.out.println(updateIthBit(10, 2, 1));
    }
}
