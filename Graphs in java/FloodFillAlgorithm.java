// Flood Fill Using DFS 

import java.util.*;

public class FloodFillAlgorithm {

    public static void floodFill(int[][] image, int sr, int sc, int newColor) {
        int oldColor = image[sr][sc];
        if (oldColor == newColor) return;

        dfs(image, sr, sc, oldColor, newColor);
    }

    public static void dfs(int[][] image, int r, int c, int oldColor, int newColor) {

        // Boundary check
        if (r < 0 || c < 0 || r >= image.length || c >= image[0].length)
            return;

        // Color mismatch
        if (image[r][c] != oldColor)
            return;

        // Fill color
        image[r][c] = newColor;

        // 4 directions
        dfs(image, r - 1, c, oldColor, newColor); // up
        dfs(image, r + 1, c, oldColor, newColor); // down
        dfs(image, r, c - 1, oldColor, newColor); // left
        dfs(image, r, c + 1, oldColor, newColor); // right
    }

    public static void main(String[] args) {

        int[][] image = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };

        floodFill(image, 1, 1, 2);

        for (int i = 0; i < image.length; i++) {
            for (int j = 0; j < image[0].length; j++) {
                System.out.print(image[i][j] + " ");
            }
            System.out.println();
        }
    }
}