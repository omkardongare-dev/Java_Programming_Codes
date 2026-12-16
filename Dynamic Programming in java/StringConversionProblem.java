// String Conversion Problem
// convert string1 to string2 with only insertion and deletion.
// print number of deletion and insertions.
// str = "pear"  str2 = "sea"

public class StringConversionProblem {

    // Function to find LCS length
    public static int lcs(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {

        String str1 = "pear";
        String str2 = "sea";

        int lcsLength = lcs(str1, str2);

        int deletions = str1.length() - lcsLength;
        int insertions = str2.length() - lcsLength;

        System.out.println("String 1: " + str1);
        System.out.println("String 2: " + str2);
        System.out.println("Number of Deletions = " + deletions);
        System.out.println("Number of Insertions = " + insertions);
    }
}
