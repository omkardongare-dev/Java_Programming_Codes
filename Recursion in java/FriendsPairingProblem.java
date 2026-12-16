// Friends Pairing Problem

public class FriendsPairingProblem {

    public static int friendPairing(int n) {
        // base case
        if (n == 1 || n == 2) {
            return n;
        }

        // single choice
        int fnm1 = friendPairing(n - 1);

        // pair choice
        int fnm2 = friendPairing(n - 2);
        int pairWays = (n - 1) * fnm2;

        // total ways
        int totalWays = fnm1 + pairWays;
        return totalWays;
    }

    public static void main(String[] args) {
        System.out.println(friendPairing(3));
    }
}
