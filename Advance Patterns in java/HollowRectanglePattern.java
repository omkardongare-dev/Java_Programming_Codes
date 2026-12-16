// print hollow rectangle pattern

import java.util.*;

public class HollowRectanglePattern {

    public static void hollow_rect(int totrowa, int totcols) {
        // outer loop
        for (int i = 1; i <= totrowa; i++) {
            // inner - columns
            for (int j = 1; j <= totcols; j++) {
                // cell-(i,j)
                if (i == 1 || i == totrowa || j == 1 || j == totcols) {
                    // boundary cell
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        hollow_rect(10, 7);
    }
}
