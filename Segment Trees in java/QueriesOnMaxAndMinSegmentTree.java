// Queries on Max and Min Segment Tree

import java.util.*;

public class QueriesOnMaxAndMinSegmentTree {

    int[] minTree;
    int[] maxTree;
    int n;

    // Constructor
    QueriesOnMaxAndMinSegmentTree(int[] arr) {
        n = arr.length;
        minTree = new int[4 * n];
        maxTree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    // Build Segment Tree
    void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            minTree[node] = arr[start];
            maxTree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        minTree[node] = Math.min(minTree[2 * node + 1], minTree[2 * node + 2]);
        maxTree[node] = Math.max(maxTree[2 * node + 1], maxTree[2 * node + 2]);
    }

    // Range Minimum Query
    int queryMin(int node, int start, int end, int L, int R) {

        if (R < start || end < L) {
            return Integer.MAX_VALUE;
        }

        if (L <= start && end <= R) {
            return minTree[node];
        }

        int mid = (start + end) / 2;

        return Math.min(
                queryMin(2 * node + 1, start, mid, L, R),
                queryMin(2 * node + 2, mid + 1, end, L, R)
        );
    }

    // Range Maximum Query
    int queryMax(int node, int start, int end, int L, int R) {

        if (R < start || end < L) {
            return Integer.MIN_VALUE;
        }

        if (L <= start && end <= R) {
            return maxTree[node];
        }

        int mid = (start + end) / 2;

        return Math.max(
                queryMax(2 * node + 1, start, mid, L, R),
                queryMax(2 * node + 2, mid + 1, end, L, R)
        );
    }

    // Main Method
    public static void main(String[] args) {

        int[] arr = {2, 5, 1, 4, 9, 3};

        QueriesOnMaxAndMinSegmentTree st =
                new QueriesOnMaxAndMinSegmentTree(arr);

        int L = 1, R = 4;

        System.out.println("Range: [" + L + ", " + R + "]");
        System.out.println("Minimum = " +
                st.queryMin(0, 0, st.n - 1, L, R));
        System.out.println("Maximum = " +
                st.queryMax(0, 0, st.n - 1, L, R));
    }
}
