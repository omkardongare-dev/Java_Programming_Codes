// Update on Segment Tree (Point Update)

import java.util.*;

public class UpdateOnSegmentTree {

    int[] tree;
    int n;

    // Constructor
    UpdateOnSegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    // Build Segment Tree
    void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Update value at index idx
    void update(int node, int start, int end, int idx, int value) {

        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (idx <= mid) {
            update(2 * node + 1, start, mid, idx, value);
        } else {
            update(2 * node + 2, mid + 1, end, idx, value);
        }

        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Range Sum Query
    int query(int node, int start, int end, int L, int R) {

        if (R < start || end < L) {
            return 0;
        }

        if (L <= start && end <= R) {
            return tree[node];
        }

        int mid = (start + end) / 2;

        return query(2 * node + 1, start, mid, L, R)
                + query(2 * node + 2, mid + 1, end, L, R);
    }

    // Main Method
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9};

        UpdateOnSegmentTree st = new UpdateOnSegmentTree(arr);

        System.out.println("Sum (1 to 3) before update = "
                + st.query(0, 0, st.n - 1, 1, 3));

        // Update index 2 to value 10
        st.update(0, 0, st.n - 1, 2, 10);

        System.out.println("Sum (1 to 3) after update = "
                + st.query(0, 0, st.n - 1, 1, 3));
    }
}
