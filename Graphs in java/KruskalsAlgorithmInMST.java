// Kruskal’s Algorithm in MST

import java.util.*;

public class KruskalsAlgorithmInMST {

    // Edge class
    static class Edge implements Comparable<Edge> {
        int src, dest, wt;

        Edge(int s, int d, int w) {
            src = s;
            dest = d;
            wt = w;
        }

        // Sort edges by weight
        public int compareTo(Edge e2) {
            return this.wt - e2.wt;
        }
    }

    // Disjoint Set
    static int[] parent;
    static int[] rank;

    static void init(int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
    }

    static int find(int x) {
        if (parent[x] == x)
            return x;
        return parent[x] = find(parent[x]); // path compression
    }

    static void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa == pb) return;

        if (rank[pa] < rank[pb]) {
            parent[pa] = pb;
        } else if (rank[pa] > rank[pb]) {
            parent[pb] = pa;
        } else {
            parent[pb] = pa;
            rank[pa]++;
        }
    }

    public static void main(String[] args) {

        int V = 4;
        ArrayList<Edge> edges = new ArrayList<>();

        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 15));
        edges.add(new Edge(0, 3, 30));
        edges.add(new Edge(1, 3, 40));
        edges.add(new Edge(2, 3, 50));

        // Sort edges
        Collections.sort(edges);

        init(V);

        int mstCost = 0;
        int count = 0;

        for (Edge e : edges) {
            if (find(e.src) != find(e.dest)) {
                union(e.src, e.dest);
                mstCost += e.wt;
                count++;
            }
            if (count == V - 1) break;
        }

        System.out.println("Minimum Cost of MST = " + mstCost);
    }
}