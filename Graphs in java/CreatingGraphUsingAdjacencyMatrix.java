// Creating Graph Using Adjacency Matrix 

import java.util.*;

public class CreatingGraphUsingAdjacencyMatrix {

    // Create Graph using Adjacency Matrix
    public static int[][] createGraph(int V) {

        int[][] graph = new int[V][V];

        // Undirected Graph
        graph[0][1] = 1;
        graph[1][0] = 1;

        graph[0][2] = 1;
        graph[2][0] = 1;

        graph[1][3] = 1;
        graph[3][1] = 1;

        graph[2][4] = 1;
        graph[4][2] = 1;

        graph[3][4] = 1;
        graph[4][3] = 1;

        return graph;
    }

    // Print Adjacency Matrix
    public static void printGraph(int[][] graph) {

        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph.length; j++) {
                System.out.print(graph[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        int V = 5; // number of vertices

        int[][] graph = createGraph(V);

        printGraph(graph);
    }
}