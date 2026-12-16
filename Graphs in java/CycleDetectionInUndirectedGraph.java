// Cycle Detection in Undirected Graph (DFS)

import java.util.ArrayList;

public class CycleDetectionInUndirectedGraph {  //O(V+E)

    // Edge class
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Create Graph
    public static void createGraph(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[1].add(new Edge(1, 0));

        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 1));

        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 2));

        graph[3].add(new Edge(3, 0));
        graph[0].add(new Edge(0, 3)); // creates cycle
    }

    // DFS for Cycle Detection
    public static boolean detectCycle(ArrayList<Edge>[] graph, int curr,
                                      boolean[] visited, int parent) {

        visited[curr] = true;

        for (Edge e : graph[curr]) {
            if (!visited[e.dest]) {
                if (detectCycle(graph, e.dest, visited, curr)) {
                    return true;
                }
            }
            // visited neighbor not parent → cycle
            else if (e.dest != parent) {
                return true;
            }
        }
        return false;
    }

    // Check cycle in graph
    public static boolean hasCycle(ArrayList<Edge>[] graph) {

        boolean[] visited = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                if (detectCycle(graph, i, visited, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int V = 4;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        System.out.println("Cycle Present: " + hasCycle(graph));
    }
}