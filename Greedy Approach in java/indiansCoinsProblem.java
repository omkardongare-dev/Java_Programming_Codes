// indians coins
// we are given an infinite supply of denominations [1,2,5,10,20,50,100,500,2000].
// find min no. of coins/notes to make change for a value v.

import java.util.*;

public class indiansCoinsProblem {

    public static void main(String[] args) {
        int[] coins = {2000, 500, 100, 50, 20, 10, 5, 2, 1}; // sorted in descending order
        int value = 987; // example value

        System.out.print("Coins used: ");

        int count = 0;
        for (int i = 0; i < coins.length; i++) {
            while (value >= coins[i]) {
                value -= coins[i];
                System.out.print(coins[i] + " ");
                count++;
            }
        }

        System.out.println("\nTotal coins/notes used = " + count);
    }
}

