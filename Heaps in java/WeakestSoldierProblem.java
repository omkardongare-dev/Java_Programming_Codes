// Weakest Soldier Problem
// we are given an mxn binary matrix of 1's (soldiers) and 0's (civilians).
// positioned in front of the civilians. that is, all the 1's will appers to the left of all the 0's in each roe.
// a row i is weaker than a row j one of the following is true:
// - the number of soliders in row i is less than the number of soliders in row j.
// - both rows have the same number of soliders and i<j.
// find the k weakest rows.
// m=4, n=4, k=2

import java.util.PriorityQueue;

public class WeakestSoldierProblem {

    static class Row {
        int index;
        int soldiers;

        Row(int index, int soldiers) {
            this.index = index;
            this.soldiers = soldiers;
        }
    }

    public static void main(String[] args) {
        int[][] mat = {
                { 1, 0, 0, 0 },
                { 1, 1, 1, 1 },
                { 1, 0, 0, 0 },
                { 1, 0, 0, 0 }
        };
        int k = 2;

        // Max Heap for k weakest rows
        PriorityQueue<Row> pq = new PriorityQueue<>(
                (a, b) -> {
                    if (a.soldiers != b.soldiers)
                        return b.soldiers - a.soldiers; // max soldiers first
                    else
                        return b.index - a.index; // higher index first
                });

        for (int i = 0; i < mat.length; i++) {
            int soldiers = 0;
            for (int val : mat[i]) {
                if (val == 1)
                    soldiers++;
                else
                    break; // since 1s are on left, 0s on right
            }

            pq.add(new Row(i, soldiers));

            if (pq.size() > k) {
                pq.remove(); // keep only k weakest
            }
        }

        // Collect results
        int[] res = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            res[i] = pq.remove().index;
        }

        // Print weakest rows
        for (int r : res) {
            System.out.print(r + " ");
        }
    }
}
