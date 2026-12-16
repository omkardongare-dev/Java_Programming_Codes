// Chocolate Problem
// We are given a bar of chocolate composed of m × n square pieces. One should break the chocolate into single squares.
// Each break of a part of the chocolate is charged a cost expressed by a positive integer.
// This cost does not depend on the size of the part that is being broken but only depends on the line the break goes along.
// Let us denote the costs of breaking along consecutive vertical lines with
// x₁, x₂, …, xₘ₋₁ and along horizontal lines with y₁, y₂, …, yₙ₋₁.
// Compute the minimum cost of breaking the whole chocolate into single squares.

import java.util.*;

public class ChocolateProblem {

    public static void main(String[] args) {

        int x[] = {2, 1, 3, 1, 4}; // vertical cuts
        int y[] = {4, 1, 2};      // horizontal cuts

        // Sort both arrays in descending order (manual sort)
        for (int i = 0; i < x.length - 1; i++) {
            for (int j = i + 1; j < x.length; j++) {
                if (x[i] < x[j]) {
                    int t = x[i]; x[i] = x[j]; x[j] = t;
                }
            }
        }

        for (int i = 0; i < y.length - 1; i++) {
            for (int j = i + 1; j < y.length; j++) {
                if (y[i] < y[j]) {
                    int t = y[i]; y[i] = y[j]; y[j] = t;
                }
            }
        }

        int h = 1, v = 1; // horizontal and vertical pieces
        int i = 0, j = 0;
        int cost = 0;

        // Greedy cutting
        while (i < x.length && j < y.length) {
            if (x[i] > y[j]) {
                cost += x[i] * h;
                v++;
                i++;
            } else {
                cost += y[j] * v;
                h++;
                j++;
            }
        }

        // Remaining cuts
        while (i < x.length) {
            cost += x[i] * h;
            i++;
        }

        while (j < y.length) {
            cost += y[j] * v;
            j++;
        }

        System.out.println("Minimum cost = " + cost);
    }
}
