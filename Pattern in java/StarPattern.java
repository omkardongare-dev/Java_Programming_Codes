// print star pattern

import java.util.*;

public class StarPattern {

    public static void main(String[] args) {

        for (int line = 1; line <= 100; line++) {
            // one line
            for (int star = 1; star <= line; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}