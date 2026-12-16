// check if the number is a power of 2 or not

import java.util.*;

public class CheckPowerofNumber {
    public static boolean isPowerOfTwo(int n) {
        return (n&(n-1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(6));
    }
}