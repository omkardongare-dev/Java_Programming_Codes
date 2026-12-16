// check if problem can be solved and print only 1 solution to n queens problem

import java.util.*;

public class OneSolutionToNQueensProblem {

    public static boolean isSafe(char board[][], int row, int col) {

        // vertical up
        for (int i = row - 1; i >= 0; i--) {
            if (board[i][col] == 'Q')
                return false;
        }

        // diagonal left up
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q')
                return false;
        }

        // diagonal right up
        for (int i = row - 1, j = col + 1; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j] == 'Q')
                return false;
        }

        return true;
    }

    public static boolean nQueens(char board[][], int row) {

        // base case → solution found
        if (row == board.length) {
            printBoard(board);
            return true;
        }

        // try each column
        for (int col = 0; col < board.length; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';

                // if solution found, stop further calls
                if (nQueens(board, row + 1)) {
                    return true;
                }

                // backtracking
                board[row][col] = 'x';
            }
        }

        return false; // no solution in this path
    }

    public static void printBoard(char board[][]) {
        System.out.println("------ One Solution ------");
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 4;
        char board[][] = new char[n][n];

        // initialize board
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = 'x';
            }
        }

        if (!nQueens(board, 0)) {
            System.out.println("No solution exists");
        }
    }
}