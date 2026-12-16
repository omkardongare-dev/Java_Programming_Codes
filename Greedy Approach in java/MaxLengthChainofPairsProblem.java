// Max Length Chain of Pairs
// you are given N pairs of numbers. in every pairs, the first number is always smaller than the second number.
// A pair (c,d) can come after pair (a,b) if b<c.
// find the longest chain which can be formed from a given set of pairs.
// pairs = (5,24) (39,60) (5,28) (27,40) (50,90)

import java.util.*;

public class MaxLengthChainofPairsProblem {

    public static void main(String[] args) {  // O(nlogn)
        // Given pairs
        int[][] pairs = { {5,24}, {39,60}, {5,28}, {27,40}, {50,90} };
        int n = pairs.length;

        // Sort pairs based on second element
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (pairs[i][1] > pairs[j][1]) {
                    int temp0 = pairs[i][0], temp1 = pairs[i][1];
                    pairs[i][0] = pairs[j][0];
                    pairs[i][1] = pairs[j][1];
                    pairs[j][0] = temp0;
                    pairs[j][1] = temp1;
                }
            }
        }

        // Find the longest chain
        int count = 1; // always pick the first pair
        int lastEnd = pairs[0][1];

        System.out.print("Longest chain: (" + pairs[0][0] + "," + pairs[0][1] + ") ");

        for (int i = 1; i < n; i++) {
            if (pairs[i][0] > lastEnd) {
                System.out.print("(" + pairs[i][0] + "," + pairs[i][1] + ") ");
                lastEnd = pairs[i][1];
                count++;
            }
        }

        System.out.println("\nLength of longest chain = " + count);
    }
}
