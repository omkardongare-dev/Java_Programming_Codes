// Bridge Using Tarjan’s Algorithm

import java.util.*;

public class BridgeInGraphUsingTarjansAlgorithm {

    static int time = 0;

    public static void dfs(int u, int parent,
                           ArrayList<ArrayList<Integer>> graph,
                           boolean[] visited,
                           int[] disc, int[] low) {

        visited[u] = true;
        disc[u] = low[u] = ++time;

        for (int v : graph.get(u)) {

            if (v == parent) continue;

            if (!visited[v]) {
                dfs(v, u, graph, visited, disc, low);

                low[u] = Math.min(low[u], low[v]);

                // Bridge condition
                if (low[v] > disc[u]) {
                    System.out.println("Bridge: " + u + " - " + v);
                }
            } else {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
    }

    public static void findBridges(int V, ArrayList<ArrayList<Integer>> graph) {

        boolean[] visited = new boolean[V];
        int[] disc = new int[V];
        int[] low = new int[V];

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs(i, -1, graph, visited, disc, low);
            }
        }
    }

    public static void main(String[] args) {

        int V = 5;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            graph.add(new ArrayList<>());
        }

        graph.get(0).add(1);
        graph.get(1).add(0);

        graph.get(1).add(2);
        graph.get(2).add(1);

        graph.get(1).add(3);
        graph.get(3).add(1);

        graph.get(3).add(4);
        graph.get(4).add(3);

        findBridges(V, graph);
    }
}