// Articulation Point using Tarjan's Algorithm (Undirected Graph)

import java.util.*;

public class ArticulationPointUsingTarjanAlgorithm {

    static class Graph {
        int V;
        ArrayList<Integer>[] adj;
        int time = 0;

        Graph(int V) {
            this.V = V;
            adj = new ArrayList[V];
            for (int i = 0; i < V; i++) {
                adj[i] = new ArrayList<>();
            }
        }

        void addEdge(int u, int v) {
            adj[u].add(v);
            adj[v].add(u);
        }

        void dfs(int u, boolean[] visited, int[] disc, int[] low,
                 int parent, boolean[] isAP) {

            visited[u] = true;
            disc[u] = low[u] = ++time;
            int children = 0;

            for (int v : adj[u]) {
                if (!visited[v]) {
                    children++;
                    dfs(v, visited, disc, low, u, isAP);

                    low[u] = Math.min(low[u], low[v]);

                    // Case 1: Non-root articulation point
                    if (parent != -1 && low[v] >= disc[u]) {
                        isAP[u] = true;
                    }
                }
                // Back edge
                else if (v != parent) {
                    low[u] = Math.min(low[u], disc[v]);
                }
            }

            // Case 2: Root articulation point
            if (parent == -1 && children > 1) {
                isAP[u] = true;
            }
        }

        void findArticulationPoints() {
            boolean[] visited = new boolean[V];
            int[] disc = new int[V];
            int[] low = new int[V];
            boolean[] isAP = new boolean[V];

            for (int i = 0; i < V; i++) {
                if (!visited[i]) {
                    dfs(i, visited, disc, low, -1, isAP);
                }
            }

            System.out.println("Articulation Points:");
            for (int i = 0; i < V; i++) {
                if (isAP[i]) {
                    System.out.println(i);
                }
            }
        }
    }

    public static void main(String[] args) {
        Graph g = new Graph(5);

        g.addEdge(0, 1);
        g.addEdge(1, 2);
        g.addEdge(2, 0);
        g.addEdge(1, 3);
        g.addEdge(3, 4);

        g.findArticulationPoints();
    }
}
