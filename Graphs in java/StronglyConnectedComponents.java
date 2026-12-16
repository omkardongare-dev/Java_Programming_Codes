// Strongly Connected Component
// Kosaraju's Algorithm
// SCC is a components in which we can reach every vertix of the components from every other vertex in that components.

import java.util.*;

public class StronglyConnectedComponents {

    // Step 1: DFS and push to stack
    public static void dfs1(ArrayList<ArrayList<Integer>> graph,
                            int curr, boolean[] vis, Stack<Integer> st) {
        vis[curr] = true;

        for (int neigh : graph.get(curr)) {
            if (!vis[neigh]) {
                dfs1(graph, neigh, vis, st);
            }
        }
        st.push(curr);
    }

    // Step 2 & 3: DFS on transposed graph
    public static void dfs2(ArrayList<ArrayList<Integer>> graph,
                            int curr, boolean[] vis) {
        vis[curr] = true;
        System.out.print(curr + " ");

        for (int neigh : graph.get(curr)) {
            if (!vis[neigh]) {
                dfs2(graph, neigh, vis);
            }
        }
    }

    public static void kosaraju(int V, ArrayList<ArrayList<Integer>> graph) {

        Stack<Integer> st = new Stack<>();
        boolean[] vis = new boolean[V];

        // Step 1
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs1(graph, i, vis, st);
            }
        }

        // Step 2: Transpose graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
            vis[i] = false;
        }

        for (int i = 0; i < V; i++) {
            for (int v : graph.get(i)) {
                transpose.get(v).add(i);
            }
        }

        // Step 3
        System.out.println("Strongly Connected Components:");
        while (!st.isEmpty()) {
            int curr = st.pop();
            if (!vis[curr]) {
                dfs2(transpose, curr, vis);
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        int V = 5;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(2);
        graph.get(2).add(1);
        graph.get(1).add(0);
        graph.get(0).add(3);
        graph.get(3).add(4);

        kosaraju(V, graph);
    }
}