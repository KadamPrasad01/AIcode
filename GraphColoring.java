import java.util.*;

public class GraphColoring {

    static int V;
    static int M; 

   
    static boolean isSafe(int[][] graph, int[] colors, int vertex, int color) {
        for (int i = 0; i < V; i++) {
            if (graph[vertex][i] == 1 && colors[i] == color) {
                return false;
            }
        }
        return true;
    }

    static boolean solve(int[][] graph, int[] colors, int vertex) {
        if (vertex == V) {
            return true;
        }

        // Try all colors
        for (int color = 1; color <= M; color++) {

            if (isSafe(graph, colors, vertex, color)) {

                colors[vertex] = color; // assign color

                // recursively color next vertex
                if (solve(graph, colors, vertex + 1)) {
                    return true;
                }

                colors[vertex] = 0; // backtrack
            }
        }

        return false;
    }

    // Print solution
    static void printSolution(int[] colors) {

        System.out.println("Vertex Colors:");

        for (int i = 0; i < V; i++) {
            System.out.println("Vertex " + i + " -> Color " + colors[i]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        V = sc.nextInt();

        int[][] graph = new int[V][V];

        System.out.println("Enter adjacency matrix:");

        for (int i = 0; i < V; i++){
            for (int j = 0; j < V; j++) {
                graph[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter number of colors: ");
        M = sc.nextInt();

        int[] colors = new int[V];

        if (solve(graph, colors, 0)) {
            printSolution(colors);
        } else {
            System.out.println("No solution exists");
        }

        sc.close();
    }
}