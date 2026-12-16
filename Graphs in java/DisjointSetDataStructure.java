// Disjoint Set Implementation 

import java.util.*;

public class DisjointSetDataStructure {

    static int[] parent;
    static int[] rank;

    // Initialize Disjoint Set
    public static void init(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i; // each element is its own parent
            rank[i] = 0;
        }
    }

    // Find with Path Compression
    public static int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    // Union by Rank
    public static void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa == pb) return;

        if (rank[pa] < rank[pb]) {
            parent[pa] = pb;
        } else if (rank[pb] < rank[pa]) {
            parent[pb] = pa;
        } else {
            parent[pb] = pa;
            rank[pa]++;
        }
    }

    public static void main(String[] args) {

        init(7);

        union(1, 3);
        union(2, 4);
        union(3, 6);
        union(1, 4);

        System.out.println(find(3)); // representative
        System.out.println(find(4)); // representative
    }
}