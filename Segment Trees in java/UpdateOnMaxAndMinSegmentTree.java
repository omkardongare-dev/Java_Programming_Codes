// Update on Max and Min Segment Tree

import java.util.*;

public class UpdateOnMaxAndMinSegmentTree {

    int[] minTree;
    int[] maxTree;
    int n;

    // Constructor
    UpdateOnMaxAndMinSegmentTree(int[] arr) {
        n = arr.length;
        minTree = new int[4 * n];
        maxTree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    // Build both Min & Max Segment Tree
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

    // Update value at index idx
    void update(int node, int start, int end, int idx, int value) {
        if (start == end) {
            minTree[node] = value;
            maxTree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid) {
            update(2 * node + 1, start, mid, idx, value);
        } else {
            update(2 * node + 2, mid + 1, end, idx, value);
        }

        minTree[node] = Math.min(minTree[2 * node + 1], minTree[2 * node + 2]);
        maxTree[node] = Math.max(maxTree[2 * node + 1], maxTree[2 * node + 2]);
    }

    // Range Minimum Query
    int queryMin(int node, int start, int end, int L, int R) {
        if (R < start || end < L) return Integer.MAX_VALUE;
        if (L <= start && end <= R) return minTree[node];
        int mid = (start + end) / 2;
        return Math.min(
                queryMin(2 * node + 1, start, mid, L, R),
                queryMin(2 * node + 2, mid + 1, end, L, R)
        );
    }

    // Range Maximum Query
    int queryMax(int node, int start, int end, int L, int R) {
        if (R < start || end < L) return Integer.MIN_VALUE;
        if (L <= start && end <= R) return maxTree[node];
        int mid = (start + end) / 2;
        return Math.max(
                queryMax(2 * node + 1, start, mid, L, R),
                queryMax(2 * node + 2, mid + 1, end, L, R)
        );
    }

    // Main Method
    public static void main(String[] args) {

        int[] arr = {2, 5, 1, 4, 9, 3};
        UpdateOnMaxAndMinSegmentTree st = new UpdateOnMaxAndMinSegmentTree(arr);

        int L = 1, R = 4;

        System.out.println("Before update:");
        System.out.println("Min in range [" + L + "," + R + "] = " + st.queryMin(0, 0, st.n - 1, L, R));
        System.out.println("Max in range [" + L + "," + R + "] = " + st.queryMax(0, 0, st.n - 1, L, R));

        // Update index 2 to value 10
        st.update(0, 0, st.n - 1, 2, 10);

        System.out.println("\nAfter update index 2 to 10:");
        System.out.println("Min in range [" + L + "," + R + "] = " + st.queryMin(0, 0, st.n - 1, L, R));
        System.out.println("Max in range [" + L + "," + R + "] = " + st.queryMax(0, 0, st.n - 1, L, R));
    }
}
