// Cycle Detection in Directed Graph (DFS)

import java.util.ArrayList;

public class CycleDetectionInDirectedGraph {

    // Edge class
    static class Edge {
        int src;
        int dest;

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
        }
    }

    // Create Directed Graph
    public static void createGraph(ArrayList<Edge>[] graph) {

        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        graph[0].add(new Edge(0, 1));
        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1)); // creates cycle
    }

    // DFS Cycle Detection
    public static boolean detectCycle(ArrayList<Edge>[] graph, int curr,
                                      boolean[] visited, boolean[] recStack) {

        visited[curr] = true;
        recStack[curr] = true;

        for (Edge e : graph[curr]) {

            if (recStack[e.dest]) {
                return true;
            }

            if (!visited[e.dest]) {
                if (detectCycle(graph, e.dest, visited, recStack)) {
                    return true;
                }
            }
        }

        recStack[curr] = false; // remove from recursion stack
        return false;
    }

    // Check cycle in graph
    public static boolean hasCycle(ArrayList<Edge>[] graph) {

        boolean[] visited = new boolean[graph.length];
        boolean[] recStack = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                if (detectCycle(graph, i, visited, recStack)) {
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