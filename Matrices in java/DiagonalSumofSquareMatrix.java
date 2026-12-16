// Diagonal Sum in a Square Matrix

//A square matrix has two diagonals:

//Primary diagonal (main diagonal):
//From top-left → bottom-right
//Example (for 3×3 matrix): elements → a[0][0], a[1][1], a[2][2]

//Secondary diagonal (anti-diagonal):
//From top-right → bottom-left
//Example: elements → a[0][n-1], a[1][n-2], a[2][n-3]
//Example Matrix:
//1   2   3
//4   5   6
//7   8   9
//Primary diagonal sum = 1 + 5 + 9 = 15
//Secondary diagonal sum = 3 + 5 + 7 = 15
//Total diagonal sum = 15 + 15 = 30
//But notice → 5 (middle element) is counted twice if n is odd. So we subtract it once.
//Final answer = 30 − 5 = 25

import java.util.*;

public class DiagonalSumofSquareMatrix {
    public static int diagonalsum(int matrix[][]) {
        int sum = 0;

        // for(int i=0; i<matrix.length; i++){
        // for(int j=0; j<matrix[0].length; j++){
        // if (i==j) {
        // sum+=matrix[i][j];
        // }
        // else if (i+j==matrix.length-1) {
        // sum+=matrix[i][j];
        // }
        // }
        // }

        for (int i = 0; i < matrix.length; i++) {
            // pd
            sum += matrix[i][i];
            // sd
            if (i != matrix.length - 1 - i) {
                sum += matrix[i][matrix.length - i - 1];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int matrix[][] = { { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 } };
        System.out.println(diagonalsum(matrix));
    }
}