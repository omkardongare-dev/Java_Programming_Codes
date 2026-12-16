// Matrix Chain Multiplication Using Recursion in Dynamic Programming

public class MatrixChainMultiplicationUsingRecursion {

    // Recursive function
    public static int mcm(int[] arr, int i, int j) {

        // Base case: single matrix
        if (i == j) {
            return 0;
        }

        int minCost = Integer.MAX_VALUE;

        // Try all possible partitions
        for (int k = i; k < j; k++) {

            int cost = mcm(arr, i, k)
                     + mcm(arr, k + 1, j)
                     + arr[i - 1] * arr[k] * arr[j];

            minCost = Math.min(minCost, cost);
        }

        return minCost;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 3};

        // Number of matrices = arr.length - 1
        int n = arr.length;

        int result = mcm(arr, 1, n - 1);

        System.out.println("Minimum number of multiplications = " + result);
    }
}
