//Connected Components Using DFS 

import java.util.ArrayList;

public class ConnectedComponents {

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

        // Component 1
        graph[0].add(new Edge(0, 1));
        graph[1].add(new Edge(1, 0));

        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 1));

        // Component 2
        graph[3].add(new Edge(3, 4));
        graph[4].add(new Edge(4, 3));
    }

    // DFS Traversal
    public static void dfs(ArrayList<Edge>[] graph, int curr, boolean[] visited) {
        visited[curr] = true;

        for (Edge e : graph[curr]) {
            if (!visited[e.dest]) {
                dfs(graph, e.dest, visited);
            }
        }
    }

    // Count Connected Components
    public static int countConnectedComponents(ArrayList<Edge>[] graph) {
        boolean[] visited = new boolean[graph.length];
        int count = 0;

        for (int i = 0; i < graph.length; i++) {
            if (!visited[i]) {
                dfs(graph, i, visited);
                count++; // one component found
            }
        }
        return count;
    }

    public static void main(String[] args) {

        int V = 5;
        ArrayList<Edge>[] graph = new ArrayList[V];

        createGraph(graph);

        System.out.println("Connected Components: " +
                countConnectedComponents(graph));
    }
}