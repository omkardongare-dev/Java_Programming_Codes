// Catalan Number Using Recursion

public class CatalansNumberUsingRecursion {

    // Recursive function to find nth Catalan number
    public static int catalan(int n) {

        // Base case
        if (n <= 1)
            return 1;

        int result = 0;

        // Recursive formula
        for (int i = 0; i < n; i++) {
            result += catalan(i) * catalan(n - i - 1);
        }

        return result;
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println("Catalan Number C(" + n + ") = " + catalan(n));
    }
}
