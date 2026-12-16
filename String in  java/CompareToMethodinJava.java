// compareTo() Method in java
// for a given set of strings, print the largest string
// "apple", "mango", "banana".

import java.util.*;

public class CompareToMethodinJava {

    public static void main(String[] args) {        // O(x*n)-->Time complaxity
        String fruits[] = { "apple", "mango", "banana" };

        String largest = fruits[0];
        for (int i = 1; i < fruits.length; i++) {
            if (largest.compareTo(fruits[i]) < 0) {
                largest = fruits[i];
            }
        }
        System.out.println(largest);
    }
}

